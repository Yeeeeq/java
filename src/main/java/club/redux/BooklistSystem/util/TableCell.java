package club.redux.BooklistSystem.util;

import lombok.Getter;
import lombok.Setter;

/**
 * <p>向前端页面表单添加单元格的类</p>
 * <p>单元格可以是纯文字，也可以是一个可以点击的链接</p>
 */
@Getter
@Setter
public class TableCell {
    private String value;
    private String url;
    private String method;

    public TableCell(String value, String url, String method) {
        this.value = value;
        this.url = url;
        this.method = method;
    }

    public TableCell(String value) {
        this.value = value;
        this.url = null;
        this.method = null;
    }
}
