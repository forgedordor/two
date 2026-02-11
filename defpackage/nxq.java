package defpackage;

import android.text.Layout;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nxq {
    public CharSequence c;
    public long a = 0;
    public long b = 0;
    public int d = 2;
    public float e = -3.4028235E38f;
    public int f = 1;
    public int g = 0;
    public float h = -3.4028235E38f;
    public int i = Integer.MIN_VALUE;
    public float j = 1.0f;
    public int k = Integer.MIN_VALUE;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mdt a() {
        Layout.Alignment alignment;
        float f = this.h;
        float f2 = -3.4028235E38f;
        if (f == -3.4028235E38f) {
            int i = this.d;
            f = i != 4 ? i != 5 ? 0.5f : 1.0f : 0.0f;
        }
        int i2 = this.i;
        if (i2 == Integer.MIN_VALUE) {
            int i3 = this.d;
            if (i3 == 1) {
                i2 = 0;
            } else if (i3 == 3) {
                i2 = 2;
            } else if (i3 != 4) {
                if (i3 != 5) {
                    i2 = 1;
                }
            }
        }
        mdt mdtVar = new mdt();
        int i4 = this.d;
        if (i4 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i4 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i4 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i4 != 4) {
            if (i4 != 5) {
                mff.f("WebvttCueParser", a.g(i4, "Unknown textAlignment: "));
                alignment = null;
            }
        }
        mdtVar.c = alignment;
        float f3 = this.e;
        int i5 = this.f;
        if (f3 == -3.4028235E38f || i5 != 0 || (f3 >= 0.0f && f3 <= 1.0f)) {
            if (f3 != -3.4028235E38f) {
                f2 = f3;
            } else if (i5 == 0) {
                f2 = 1.0f;
            }
        }
        mdtVar.c(f2, i5);
        mdtVar.e = this.g;
        mdtVar.f = f;
        mdtVar.g = i2;
        float f4 = this.j;
        if (i2 == 0) {
            f = 1.0f - f;
        } else if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException(String.valueOf(i2));
            }
        } else if (f <= 0.5f) {
            f += f;
        } else {
            float f5 = 1.0f - f;
            f = f5 + f5;
        }
        mdtVar.h = Math.min(f4, f);
        mdtVar.j = this.k;
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            mdtVar.a = charSequence;
        }
        return mdtVar;
    }
}
