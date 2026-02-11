package defpackage;

import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxsi implements cxsf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cxsf
    public final String a(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll("[0-9]", "0");
    }
}
