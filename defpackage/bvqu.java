package defpackage;

import com.android.vcard.VCardConstants;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvqu {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (1 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (2 int)) ? (wrap:java.lang.String:SGET  A[WRAPPED] com.android.vcard.VCardConstants.PROPERTY_END java.lang.String) : ("MIDDLE")) : ("START") */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String a(int i) {
        return i != 1 ? i != 2 ? VCardConstants.PROPERTY_END : "MIDDLE" : "START";
    }
}
