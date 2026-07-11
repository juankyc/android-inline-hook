// Copyright (c) 2021-2022 ByteDance Inc.
//
// Permission is hereby granted, free of charge, to any person obtaining a copy
// of this software and associated documentation files (the "Software"), to deal
// in the Software without restriction, including without limitation the rights
// to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
// copies of the Software, and to permit persons to whom the Software is
// furnished to do so, subject to the following conditions:
//
// The above copyright notice and this permission notice shall be included in all
// copies or substantial portions of the Software.
//
// THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
// IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
// FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
// AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
// LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
// OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
// SOFTWARE.
//

// Created by Kelun Cai (caikelun@bytedance.com) on 2021-04-11.

package com.bytedance.shadowhook.sample;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.bytedance.shadowhook.ShadowHook;
import com.bytedance.shadowhook.systest.SysTest;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class MainActivity extends AppCompatActivity {

    private static final String tag = "shadowhook_tag";
    private boolean hookee2Loaded = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.adbCommand).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("adb_command", ((TextView) v).getText());
                if (clipboard != null) {
                    clipboard.setPrimaryClip(clip);
                    Toast.makeText(MainActivity.this, R.string.copy_adb_success, Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putBoolean("hookee2Loaded", hookee2Loaded);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        hookee2Loaded = savedInstanceState.getBoolean("hookee2Loaded");
        if (hookee2Loaded) {
            updateLoadButton();
        }
    }

    private void updateLoadButton() {
        Button btn = findViewById(R.id.unitTestLoad);
        btn.setEnabled(false);
        btn.setText(R.string.lib_loaded);
    }

    public void onUnitTestHookSymAddrClick(View view) {
        NativeHandler.nativeHookSymAddr(Build.VERSION.SDK_INT);
        Toast.makeText(this, R.string.hook_success, Toast.LENGTH_SHORT).show();
    }

    public void onUnitTestHookSymNameClick(View view) {
        NativeHandler.nativeHookSymName(Build.VERSION.SDK_INT);
        Toast.makeText(this, R.string.hook_success, Toast.LENGTH_SHORT).show();
    }

    public void onUnitTestUnhookClick(View view) {
        NativeHandler.nativeUnhook();
        Toast.makeText(this, R.string.unhook_success, Toast.LENGTH_SHORT).show();
    }

    public void onUnitTestLoadClick(View view) {
        if(!hookee2Loaded) {
            hookee2Loaded = true;
            System.loadLibrary("hookee2");
            updateLoadButton();
        }
    }

    public void onUnitTestRunClick(View view) {
        NativeHandler.nativeRun(hookee2Loaded);
        Toast.makeText(this, R.string.run_success, Toast.LENGTH_SHORT).show();
    }

    public void onSystemTestHookClick(View view) {
        SysTest.hook();
        Toast.makeText(this, R.string.hook_success, Toast.LENGTH_SHORT).show();
    }

    public void onSystemTestUnhookClick(View view) {
        SysTest.unhook();
        Toast.makeText(this, R.string.unhook_success, Toast.LENGTH_SHORT).show();
    }

    public void onSystemTestRunClick(View view) {
        SysTest.run();
        Toast.makeText(this, R.string.run_success, Toast.LENGTH_SHORT).show();
    }

    public void onGetRecordsClick(View view) {
        String records = ShadowHook.getRecords();
//        String records = ShadowHook.getRecords(ShadowHook.RecordItem.CALLER_LIB_NAME, ShadowHook.RecordItem.OP, ShadowHook.RecordItem.LIB_NAME, ShadowHook.RecordItem.SYM_NAME, ShadowHook.RecordItem.ERRNO, ShadowHook.RecordItem.STUB);
        if (records != null) {
            for (String line : records.split("\n")) {
                Log.i(tag, line);
            }
            Toast.makeText(this, R.string.records_success, Toast.LENGTH_SHORT).show();
        }
    }

    public void onDumpRecordsClick(View view) {
        String pathname = getApplicationContext().getFilesDir() + "/shadowhook_records.txt";
        NativeHandler.nativeDumpRecords(pathname);

        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(pathname));
            String line;
            while ((line = br.readLine()) != null) {
                Log.i(tag, line);
            }
        } catch (Throwable ignored) {
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (Exception ignored) {
                }
            }
            Toast.makeText(this, R.string.records_success, Toast.LENGTH_SHORT).show();
        }
    }
}
