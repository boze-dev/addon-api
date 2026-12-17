# Boze Addon API
Boze API is an addon api for developers looking to create custom addons for the [Boze Utility Mod](https://boze.dev/), a versatile Minecraft anarchy utility mod. This API lets you to seamlessly integrate your own features (modules, commands, etc.) into the Boze Utility Mod.

## Compatibility
Boze API supports the following Minecraft version: 1.21.8, 1.21.10, 1.21.11, 26.1.2, 26.2, 26.3, 26.4

Older versions are no longer updated, see [tags](https://github.com/boze-dev/addon-api/tags) for the archived branches.

## Documentation
All the information you need to get started with Boze API can be found in our comprehensive Javadocs. Visit [docs.boze.dev](https://docs.boze.dev/) to access the API documentation. The Javadocs provide detailed information about the API's classes, methods, and usage, making it easier for you to develop custom addons and utilities.

## Example Addon
If you're new to Boze API and need a hands-on example to kickstart your development, check out our [example addon](https://github.com/boze-dev/example-addon). This repository serves as a practical reference, showcasing a boilerplate implementation of the API, demonstrating how to get started with creating addons for the Boze Utility Mod. Feel free to explore, modify, and learn from the example addon's source code.

## Getting Started
To begin using the Boze API, follow these steps:

1. **Download Boze Utility Mod**: First, make sure you have the Boze Utility Mod installed in your Minecraft client. You can download it from the [boze.dev dashboard](https://boze.dev/dashboard).

2. **Setup your development environment**: Use the [example addon](https://github.com/boze-dev/example-addon) as a template, to get started, open it in IntellJ or the editor of your choice.

3. **Test it ingame**: Run the `runBoze` gradle task (`./gradlew runBoze`). It launches the Boze client through the real loader with your addon already loaded, so you can verify it in-game without copying jars around. When you're ready to ship, run the `build` task and grab the jar from `build/libs/`.

## Issues and Support
If you encounter any issues, have questions, or need assistance, please visit our [discord server](https://discord.gg/unyhSbS5G6
) to report issues and seek support. Our active community and development team are here to help.

We look forward to seeing the amazing addons you create with it!
