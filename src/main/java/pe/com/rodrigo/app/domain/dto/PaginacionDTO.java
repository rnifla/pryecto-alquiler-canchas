package pe.com.rodrigo.app.domain.dto;

import java.util.List;

public class PaginacionDTO<T> {
    public List<T> items;
    public long total;
}

