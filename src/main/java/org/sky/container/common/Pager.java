package org.sky.container.common;

import lombok.Data;

import java.util.HashMap;
import java.util.List;

@Data
public class Pager<T> {
    private static int PAGE_SIZE = 10;
    private static int PAGE_NUM = 1;
    private int pageSize=PAGE_SIZE;
    private int pageNum=PAGE_NUM;
    private List<T> rows;//查询结果集合
    private long total;//总记录数


}
