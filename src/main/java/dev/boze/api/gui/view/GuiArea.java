package dev.boze.api.gui.view;

import dev.boze.api.gui.util.Rect;

/**
 * A spot of a {@link GuiView} that can be clicked, and what it is. Views report theirs with
 * {@link GuiView#clickableAreas()}.
 *
 * @param kind   What it is
 * @param target What it acts on: a {@link dev.boze.api.gui.model.GuiCategory}, {@link dev.boze.api.gui.model.GuiModule},
 *               {@link dev.boze.api.gui.model.GuiSetting}, {@link dev.boze.api.gui.editor.GuiEditor},
 *               {@link dev.boze.api.gui.editor.ListEntry}, {@link dev.boze.api.gui.editor.RowAction},
 *               {@link dev.boze.api.gui.editor.EditorButton} or {@link dev.boze.api.gui.editor.EditorControl}. Null when
 *               there is none; any other object counts as none.
 * @param label  The text shown on it, or for an icon or a spot without text a word for what it does, or null. A search
 *               field's is its query, and another text field's its name or placeholder.
 * @param rect   Its bounds in GUI-scaled pixels, cut to the part that takes clicks
 */
public record GuiArea(AreaKind kind, Object target, String label, Rect rect) {
}
