
package com.logistics;

import com.logistics.gui.LoginFrame;
import com.logistics.service.ParcelManager;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        ParcelManager manager = new ParcelManager();

        SwingUtilities.invokeLater(() -> {
            new LoginFrame(manager);
        });
    }
}
