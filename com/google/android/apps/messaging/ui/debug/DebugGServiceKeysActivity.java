package com.google.android.apps.messaging.ui.debug;

import android.os.Bundle;
import com.google.android.apps.messaging.R;
import defpackage.cuhe;
import defpackage.cxss;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class DebugGServiceKeysActivity extends cxss {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukc
    public final cuhe fa() {
        return cuhe.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukc, defpackage.cukp, defpackage.ecdl, defpackage.eg, defpackage.abi, defpackage.hl, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.debug_gservicekeys_activity);
        setTitle("Auto-ramp Overrides / GService keys");
    }
}
