package com.example.fmprobe;

import android.app.Activity;
import android.os.Bundle;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.hardware.usb.UsbManager;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.List;
import java.util.ArrayList;

public class MainActivity extends Activity {
    private StringBuilder report = new StringBuilder();

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        TextView view = new TextView(this);
        view.setTextSize(15);
        view.setPadding(24, 24, 24, 24);
        view.setText("در حال بررسی دستگاه...");
        ScrollView scroll = new ScrollView(this);
        scroll.addView(view);
        setContentView(scroll);
        report.append("FM Probe S98 Pro\nگزارش تشخیصی، بدون تغییر تنظیمات گوشی\n\n");
        add("مدل", android.os.Build.MODEL);
        add("سازنده", android.os.Build.MANUFACTURER);
        add("نسخه اندروید", android.os.Build.VERSION.RELEASE);
        add("شناسه دستگاه", android.os.Build.DEVICE);
        add("سخت‌افزار", android.os.Build.HARDWARE);
        add("پردازنده", System.getProperty("os.arch"));
        PackageManager pm = getPackageManager();
        report.append("\nقابلیت‌های اعلام‌شده سیستم:\n");
        String[] features = {"android.hardware.fm", "android.hardware.radio.fm", "android.hardware.usb.host"};
        for (String f : features) report.append(f).append(": ").append(pm.hasSystemFeature(f) ? "YES" : "NO").append("\n");
        report.append("\nبسته‌های نصب‌شده مرتبط با FM/Radio:\n");
        List<android.content.pm.PackageInfo> packages = pm.getInstalledPackages(0);
        int found = 0;
        for (android.content.pm.PackageInfo p : packages) {
            String n = p.packageName.toLowerCase();
            if (n.contains("fm") || n.contains("radio")) {
                report.append(p.packageName).append("\n");
                found++;
            }
        }
        if (found == 0) report.append("موردی از فهرست قابل‌مشاهده پیدا نشد.\n");
        AudioManager am = (AudioManager)getSystemService(Context.AUDIO_SERVICE);
        report.append("\nدستگاه‌های صوتی متصل:\n");
        for (AudioDeviceInfo d : am.getDevices(AudioManager.GET_DEVICES_ALL)) {
            report.append("نوع=").append(d.getType()).append(" | نام=").append(d.getProductName()).append(" | ورودی=").append(d.isSource()).append(" | خروجی=").append(d.isSink()).append("\n");
        }
        UsbManager um = (UsbManager)getSystemService(Context.USB_SERVICE);
        report.append("\nتعداد USB deviceهای قابل‌مشاهده: ").append(um.getDeviceList().size()).append("\n");
        report.append("\nتوجه: این برنامه فقط اطلاعات قابل‌دسترسی از API عمومی اندروید را می‌خواند؛ گیرنده FM را روشن نمی‌کند و نتیجه، وجود آنتن داخلی را به‌تنهایی اثبات نمی‌کند.\n");
        view.setText(report.toString());
    }

    private void add(String label, String value) {
        report.append(label).append(": ").append(value == null ? "نامشخص" : value).append("\n");
    }
}
