package com.yinxl.usercenter.shared.api;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PageResult<T> {
    private long pageNo;
    private long pageSize;
    private long total;
    private List<T> records;
}

