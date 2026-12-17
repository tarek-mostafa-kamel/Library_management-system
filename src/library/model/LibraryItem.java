package library.model;

import java.util.UUID;

public abstract class LibraryItem {

    private String title;
    private String category;
    private String copyId;
    private boolean isAvailable;

    protected LibraryItem(String title, String category) {
        this.title = title;
        this.category = category;
        this.isAvailable = true;
        this.copyId = nextCopyId();
    }

    // Shallow-copies immutable fields and always assigns a new copyId.
    protected LibraryItem(LibraryItem source) {
        this.title = source.title;
        this.category = source.category;
        this.isAvailable = true;
        this.copyId = nextCopyId();
    }

    private static String nextCopyId() {
        // Copy IDs must stay unique across restarts and independent JVMs.
        return "CPY-" + UUID.randomUUID();
    }

    public abstract LibraryItem clone();

    public abstract String getType();

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getCopyId() {
        return copyId;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void restorePersistedState(String copyId, boolean available) {
        this.copyId = copyId;
        this.isAvailable = available;
    }

    @Override
    public String toString() {
        return getType() + " | " + title + " | " + copyId;
    }
}
