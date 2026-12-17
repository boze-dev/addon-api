package dev.boze.api.addon;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Container class for addon command dispatching
 * <br>
 * Each addon has its own dispatcher that manages its commands
 * <br>
 * The dispatcher handles command registration, execution, and provides access to all registered commands
 * <br>
 * All addons must use this to register and handle commands
 */
public class AddonDispatcher {

    /**
     * The underlying command dispatcher
     */
    public static final CommandDispatcher<SuggestionContext> dispatcher = new CommandDispatcher<>();

    /**
     * List of registered commands
     */
    private final List<AddonCommand> commands = new ArrayList<>();

    /**
     * Gets the underlying command dispatcher
     * <br>
     * This can be used for advanced command handling
     *
     * @return The command dispatcher
     */
    public CommandDispatcher<SuggestionContext> getDispatcher() {
        return dispatcher;
    }

    /**
     * Dispatches a command using the default client command source
     * <br>
     * This is the most common way to execute commands
     *
     * @param command The command to dispatch
     * @throws CommandSyntaxException If the command has a syntax error
     */
    public void dispatch(String command) throws CommandSyntaxException {
        dispatch(command, new ClientCommandSource());
    }

    /**
     * Dispatches a command with a specific command source
     * <br>
     * This allows for custom command execution contexts
     *
     * @param command The command to dispatch
     * @param source The command source to use
     * @throws CommandSyntaxException If the command has a syntax error
     */
    public void dispatch(String command, SuggestionContext source) throws CommandSyntaxException {
        getDispatcher().execute(command, source);
    }

    /**
     * Registers a single command
     * <br>
     * The command will be added to the list of commands and registered with the dispatcher
     *
     * @param command The command to register
     */
    public void registerCommand(AddonCommand command) {
        commands.add(command);
        command.register(dispatcher);
    }

    /**
     * Registers multiple commands at once
     * <br>
     * Each command will be added to the list of commands and registered with the dispatcher
     *
     * @param commands The commands to register
     */
    public void registerCommands(AddonCommand... commands) {
        for (AddonCommand command : commands) {
            registerCommand(command);
        }
    }

    /**
     * Gets all registered commands
     * <br>
     * This can be used to get information about available commands
     *
     * @return List of all registered commands
     */
    public List<AddonCommand> getCommands() {
        return commands;
    }

    /**
     * Command source for client side commands, with all permissions
     * <br>
     * Reads players, teams, levels and registries from the current server connection, and works without one
     */
    public static final class ClientCommandSource implements SuggestionContext {
        private static SuggestionContext connection() {
            ClientPacketListener connection = Minecraft.getInstance().getConnection();
            return connection != null ? connection.getSuggestionsProvider() : null;
        }

        @Override
        public PermissionSet permissions() {
            return PermissionSet.ALL_PERMISSIONS;
        }

        @Override
        public Collection<String> onlinePlayerNames() {
            SuggestionContext connection = connection();
            return connection != null ? connection.onlinePlayerNames() : List.of();
        }

        @Override
        public Collection<String> allTeams() {
            SuggestionContext connection = connection();
            return connection != null ? connection.allTeams() : List.of();
        }

        @Override
        public Stream<Identifier> availableSounds() {
            return Minecraft.getInstance().getSoundManager().getAvailableSounds().stream();
        }

        @Override
        public Stream<Identifier> availablePostEffects() {
            return Minecraft.getInstance().getShaderManager().getAvailablePostEffects();
        }

        @Override
        public MinecraftServer server() {
            return null;
        }

        @Override
        public Level level() {
            return Minecraft.getInstance().level;
        }

        @Override
        public Set<ResourceKey<Level>> levels() {
            SuggestionContext connection = connection();
            return connection != null ? connection.levels() : Set.of();
        }

        @Override
        public Entity entity() {
            return Minecraft.getInstance().player;
        }

        @Override
        public Vec3 position() {
            Entity entity = entity();
            return entity != null ? entity.position() : Vec3.ZERO;
        }

        @Override
        public HolderLookup.Provider holderLookups() {
            SuggestionContext connection = connection();
            return connection != null ? connection.holderLookups() : RegistryAccess.EMPTY;
        }

        @Override
        public FeatureFlagSet enabledFeatures() {
            SuggestionContext connection = connection();
            return connection != null ? connection.enabledFeatures() : FeatureFlags.DEFAULT_FLAGS;
        }

        @Override
        public CompletableFuture<Suggestions> suggestObjectiveNames(CommandContext<?> context, SuggestionsBuilder builder) {
            return Suggestions.empty();
        }

        @Override
        public CompletableFuture<Suggestions> customSuggestion(CommandContext<?> context) {
            return Suggestions.empty();
        }

        @Override
        public <E> CompletableFuture<Suggestions> suggestRegistryElements(CommandContext<?> context, ResourceKey<? extends Registry<? extends E>> key, SuggestionContext.ElementSuggestionType elements, SuggestionsBuilder builder, Predicate<E> filter) {
            return holderLookups().lookup(key).map(registry -> {
                suggestRegistryElements(registry, elements, builder, filter);
                return builder.buildFuture();
            }).orElseGet(Suggestions::empty);
        }
    }
}
