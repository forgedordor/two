package defpackage;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nvs {
    public final List a = new ArrayList();
    public final List b = new ArrayList();
    public final StringBuilder c = new StringBuilder();
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nvs(int i, int i2) {
        e(i);
        this.h = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void h(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
        if (i3 == -1) {
            return;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void i(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void j(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0015 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SpannableString a() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.c);
        int length = spannableStringBuilder.length();
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        while (true) {
            List list = this.a;
            if (i5 >= list.size()) {
                break;
            }
            nvr nvrVar = (nvr) list.get(i5);
            boolean z2 = nvrVar.b;
            int i7 = nvrVar.a;
            if (i7 != 8) {
                z = i7 == 7;
                if (i7 != 7) {
                    i4 = nvt.a[i7];
                }
            }
            int i8 = nvrVar.c;
            i5++;
            if (i8 != (i5 < list.size() ? ((nvr) list.get(i5)).c : length)) {
                if (i != -1) {
                    if (!z2) {
                        j(spannableStringBuilder, i, i8);
                        i = -1;
                    }
                    if (i2 == -1) {
                        if (!z) {
                            i(spannableStringBuilder, i2, i8);
                            i2 = -1;
                        }
                        if (i4 != i3) {
                            h(spannableStringBuilder, i6, i8, i3);
                            i6 = i8;
                            i3 = i4;
                        }
                    } else {
                        i2 = -1;
                    }
                    if (i2 == -1 && z) {
                        i2 = i8;
                    }
                    if (i4 != i3) {
                    }
                } else {
                    i = -1;
                }
                if (i == -1 && z2) {
                    i = i8;
                }
                if (i2 == -1) {
                }
                if (i2 == -1) {
                    i2 = i8;
                }
                if (i4 != i3) {
                }
            }
        }
        if (i != -1 && i != length) {
            j(spannableStringBuilder, i, length);
        }
        if (i2 != -1 && i2 != length) {
            i(spannableStringBuilder, i2, length);
        }
        if (i6 != length) {
            h(spannableStringBuilder, i6, length, i3);
        }
        return new SpannableString(spannableStringBuilder);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final mdu b(int i) {
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = 0;
        while (true) {
            List list = this.b;
            if (i2 >= list.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) list.get(i2));
            spannableStringBuilder.append('\n');
            i2++;
        }
        spannableStringBuilder.append((CharSequence) a());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i3 = this.e + this.f;
        int length = (32 - i3) - spannableStringBuilder.length();
        if (i == Integer.MIN_VALUE) {
            int i4 = i3 - length;
            i = (this.g != 2 || (Math.abs(i4) >= 3 && length >= 0)) ? (this.g != 2 || i4 <= 0) ? 0 : 2 : 1;
        }
        if (i != 1) {
            if (i == 2) {
                i3 = 32 - length;
            }
            f = ((i3 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f = 0.5f;
        }
        int i5 = this.d;
        if (i5 > 7) {
            i5 -= 17;
        } else if (this.g == 1) {
            i5 -= this.h - 1;
        }
        mdt mdtVar = new mdt();
        mdtVar.a = spannableStringBuilder;
        mdtVar.c = Layout.Alignment.ALIGN_NORMAL;
        mdtVar.c(i5, 1);
        mdtVar.f = f;
        mdtVar.g = i;
        return mdtVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(char c) {
        StringBuilder sb = this.c;
        if (sb.length() < 32) {
            sb.append(c);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        nvr nvrVar;
        int i;
        StringBuilder sb = this.c;
        int length = sb.length();
        if (length <= 0) {
            return;
        }
        sb.delete(length - 1, length);
        List list = this.a;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0 || (i = (nvrVar = (nvr) list.get(size)).c) != length) {
                return;
            } else {
                nvrVar.c = i - 1;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i) {
        this.g = i;
        this.a.clear();
        this.b.clear();
        this.c.setLength(0);
        this.d = 15;
        this.e = 0;
        this.f = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i, boolean z) {
        this.a.add(new nvr(i, z, this.c.length()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g() {
        return this.a.isEmpty() && this.b.isEmpty() && this.c.length() == 0;
    }
}
