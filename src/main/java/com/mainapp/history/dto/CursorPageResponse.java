package com.mainapp.history.dto;

import java.util.List;

public class CursorPageResponse<T> {

    public List<T> data;
    public Long nextCursor;

    public CursorPageResponse(List<T> data, Long nextCursor) {
        this.data = data;
        this.nextCursor = nextCursor;
    }
}
