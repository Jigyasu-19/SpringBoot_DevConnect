package com.devconnect.DevConnect.model;

import java.io.Serializable;
import java.util.Objects;

public class DeveloperId implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;

    public DeveloperId() {
    }

    public DeveloperId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeveloperId)) {
            return false;
        }
        DeveloperId that = (DeveloperId) other;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
