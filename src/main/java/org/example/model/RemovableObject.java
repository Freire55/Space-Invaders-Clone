package org.example.model;

import java.util.List;

public interface RemovableObject<T> extends Entity{
    void remove(List<T> entities);
}
