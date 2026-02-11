package com.google.android.gms.duokit;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.R;
import defpackage.a;
import defpackage.dcur;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class DuoKitContainerActivity extends Activity {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Context context, boolean z, ArrayList arrayList) {
        Intent intentAddFlags = new Intent(true != z ? "com.google.android.gms.duokit.action.LAUNCH_DUO" : "com.google.android.gms.duokit.action.REGISTER_DUO").setClassName(context, DuoKitContainerActivity.class.getName()).addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
        if (!arrayList.isEmpty()) {
            intentAddFlags.putStringArrayListExtra("com.google.android.apps.tachyon.extra.CALLEES", arrayList);
        }
        context.startActivity(intentAddFlags);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void b() {
        String str = getIntent().hasExtra("com.google.android.apps.tachyon.extra.REFERRER") ? String.format("%s-%s-%s", "duokit", getPackageName(), getIntent().getStringExtra("com.google.android.apps.tachyon.extra.REFERRER")) : String.format("%s-%s", "duokit", getPackageName());
        try {
            startActivityForResult(new Intent("android.intent.action.VIEW").setData(Uri.parse(String.format("market://details?id=%s&allow_update=1&referrer=%s", "com.google.android.apps.tachyon", str))).putExtra("overlay", true).putExtra("callerId", getPackageName()).putExtra("referrer", str).putExtra("allow_update", true).setPackage("com.android.vending"), 0);
        } catch (ActivityNotFoundException e) {
            Log.w("DuoKitContainerActivity", "Cannot launch AlleyOop activity", e);
            dcur.a(this);
        }
        finish();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c() {
        d(new Intent("android.intent.action.MAIN").setPackage("com.google.android.apps.tachyon"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(Intent intent) {
        e(intent, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(Intent intent, int i) {
        intent.putExtra("com.google.android.gms.duokit.extra.DUOKIT_VERSION", "0.0.1");
        if (getIntent().getStringExtra("com.google.android.apps.tachyon.extra.REFERRER") != null) {
            intent.putExtra("com.google.android.apps.tachyon.extra.REFERRER", getIntent().getStringExtra("com.google.android.apps.tachyon.extra.REFERRER"));
        }
        try {
            startActivityForResult(intent, i);
        } catch (ActivityNotFoundException e) {
            Log.e("DuoKitContainerActivity", "No activity found to handle intent", e);
            Toast.makeText(this, R.string.no_activity_found_error, 0).show();
        }
        if (i == 0) {
            finish();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    protected final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (Log.isLoggable("DuoKitContainerActivity", 4)) {
            Log.i("DuoKitContainerActivity", a.s(i2, i, "onActivityResult with requestCode: ", ", resultCode: "));
        }
        if (i == 100) {
            if (i2 != 0) {
                finish();
            } else {
                Log.w("DuoKitContainerActivity", "Start group request failed, try to launch Duo");
                c();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onCreate(Bundle bundle) {
        char c;
        super.onCreate(bundle);
        String action = getIntent().getAction();
        if (action == null) {
            Log.e("DuoKitContainerActivity", "null action");
            finish();
            return;
        }
        switch (action.hashCode()) {
            case -1769882372:
                if (!action.equals("com.google.android.gms.duokit.action.LAUNCH_DUO")) {
                    c = 65535;
                    break;
                } else {
                    c = 1;
                    break;
                }
            case -1611836229:
                if (action.equals("com.google.android.gms.duokit.action.INSTALL_DUO_VIA_ALLEYOOP")) {
                    c = 0;
                    break;
                }
                break;
            case -704052074:
                if (action.equals("com.google.android.gms.duokit.action.DUO_START_GROUP_FLOW")) {
                    c = 4;
                    break;
                }
                break;
            case 179439980:
                if (action.equals("com.google.android.gms.duokit.action.REGISTER_DUO")) {
                    c = 2;
                    break;
                }
                break;
            case 1616149577:
                if (action.equals("com.google.android.gms.duokit.action.DUO_CALL")) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c == 0) {
            b();
            return;
        }
        if (c == 1) {
            c();
            return;
        }
        if (c == 2) {
            Intent intent = new Intent("com.google.android.apps.tachyon.action.REGISTER").setPackage("com.google.android.apps.tachyon");
            if (getIntent().hasExtra("com.google.android.apps.tachyon.extra.CALLEES")) {
                intent.putExtra("com.google.android.apps.tachyon.extra.CALLEES", getIntent().getStringArrayListExtra("com.google.android.apps.tachyon.extra.CALLEES"));
            }
            d(intent);
            return;
        }
        if (c == 3) {
            d(new Intent("com.google.android.apps.tachyon.action.CALL").setPackage("com.google.android.apps.tachyon").setData(getIntent().getData()).putExtra("com.google.android.apps.tachyon.extra.IS_AUDIO_ONLY", getIntent().getBooleanExtra("com.google.android.apps.tachyon.extra.IS_AUDIO_ONLY", false)));
        } else if (c == 4) {
            e(new Intent("com.google.android.apps.tachyon.action.CALL_GROUP_MEMBERS").setPackage("com.google.android.apps.tachyon").putStringArrayListExtra("members", getIntent().getStringArrayListExtra("members")), 100);
        } else {
            Log.e("DuoKitContainerActivity", "Container activity called without an action! Not launching any activity.");
            finish();
        }
    }
}
