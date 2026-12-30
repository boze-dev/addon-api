package dev.boze.api.gui.view;

/**
 * What a {@link GuiArea} is.
 */
public enum AreaKind {
    /**
     * A category, such as its header or its row in a list of categories.
     */
    CATEGORY,

    /**
     * A module's row or header.
     */
    MODULE,

    /**
     * A setting's row.
     */
    SETTING,

    /**
     * A row in an editor or in a list of search results.
     */
    ROW,

    /**
     * An icon button in a {@link #ROW}, such as the one that deletes it.
     */
    ROW_ACTION,

    BUTTON,

    /**
     * The track of a slider. A press at a fraction of its width slides to that fraction, except that on a range a press
     * between its two ends may grab both.
     */
    SLIDER,

    /**
     * A switch or checkbox that is not a setting's row, such as the one that turns a module on.
     */
    TOGGLE,

    /**
     * A text field.
     */
    TEXT,

    TAB,

    /**
     * A search field.
     */
    SEARCH,

    /**
     * Where the mouse wheel scrolls something. It takes no clicks.
     */
    SCROLL,

    /**
     * Something a left press drags, such as a window's title bar or a HUD element.
     */
    DRAG,

    /**
     * Anything else that takes clicks, such as a window's background, which keeps them from what lies under it.
     */
    OTHER
}
