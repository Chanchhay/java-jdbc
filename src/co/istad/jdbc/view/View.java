package co.istad.jdbc.view;


import co.istad.jdbc.config.DatabaseConfig;
import co.istad.jdbc.modal.Product;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class View {
    public static void printMenu() {
        CellStyle cellStyle = new CellStyle(CellStyle.HorizontalAlign.center);
        Table table = new Table(1, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.setColumnWidth(0, 50, 100);
        table.addCell("Application Menu", cellStyle);
        table.addCell("1)List All  2)Search  3)Add new  4)Update", cellStyle);
        table.addCell("5)Delete  0)Exit", cellStyle);
        print(table.render(), true);
    }

    public static void printProductList(List<Product> products) {
        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX);
            table.addCell("id");
            table.addCell("code");
            table.addCell("name");
            table.addCell("price");
            table.addCell("qty");
            table.addCell("status");

            for (Product product: products) {
                table.addCell(product.getId().toString());
                table.addCell(product.getCode());
                table.addCell(product.getName());
                table.addCell(product.getPrice().toString());
                table.addCell(product.getQty().toString());
                table.addCell(product.getStatus().toString());
            }

            print(table.render(), true);
    }

    public static void print(String text, boolean isNewLine) {
        if (isNewLine)
            System.out.println(text);
        else
            System.out.print(text);
    }

    public static void printHeader(String text) {
        Table table = new Table(1,
                BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell(text);
        print(table.render(), true);
    }
}

