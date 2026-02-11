package defpackage;

import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxse implements cxsf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cxsf
    public final String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replace("\"", "\"\"");
    }
}
