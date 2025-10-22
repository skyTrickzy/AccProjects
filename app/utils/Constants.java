package src.app.utils;

import java.awt.*;

public class Constants {
    public static final int FRAME_WIDTH = 1000;
    public static final int FRAME_HEIGHT = 700;
    public static final Font HEADER_FONT_ARIAL = new Font("Arial", Font.BOLD, 36);
    public static final String[] INDICATORS =
            {
                    "New Transaction", "Transactions", "Accounts",
                    "General Journal", "General Ledger", "Balance Sheet"
            };
    public static final Color BG_COLOR = new Color(224, 224, 224);

    public static final String[] ACCOUNTS = {"Cash [Asset]", "Inventory [Asset]"};
}

