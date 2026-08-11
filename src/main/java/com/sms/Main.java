
package com.sms;

import javax.swing.SwingUtilities;
import com.sms.ui.StudentManagementFrame;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            StudentManagementFrame frame =
                    new StudentManagementFrame();

            frame.setVisible(true);
        });
    }
}

