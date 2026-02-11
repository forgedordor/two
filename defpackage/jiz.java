package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import androidx.compose.ui.platform.AndroidComposeView;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jiz implements ViewTranslationCallback {
    public static final jiz a = new jiz();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private jiz() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onClearTranslation(View view) {
        int i;
        jrn jrnVar;
        view.getClass();
        ied iedVar = ((AndroidComposeView) view).s;
        iedVar.h = 1;
        ctj ctjVarG = iedVar.g();
        Object[] objArr = ctjVarG.c;
        long[] jArr = ctjVarG.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = i2 - length;
                    int i4 = 0;
                    while (true) {
                        i = 8 - ((~i3) >>> 31);
                        if (i4 >= i) {
                            break;
                        }
                        if ((255 & j) < 128) {
                            jsc jscVar = ((jsn) objArr[(i2 << 3) + i4]).a.c;
                            if (jsd.a(jscVar, jte.C) != null && (jrnVar = (jrn) jsd.a(jscVar, jsa.m)) != null) {
                            }
                        }
                        j >>= 8;
                        i4++;
                    }
                    if (i != 8) {
                        break;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onHideTranslation(View view) {
        int i;
        jrn jrnVar;
        view.getClass();
        ied iedVar = ((AndroidComposeView) view).s;
        iedVar.h = 1;
        ctj ctjVarG = iedVar.g();
        Object[] objArr = ctjVarG.c;
        long[] jArr = ctjVarG.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = i2 - length;
                    int i4 = 0;
                    while (true) {
                        i = 8 - ((~i3) >>> 31);
                        if (i4 >= i) {
                            break;
                        }
                        if ((255 & j) < 128) {
                            jsc jscVar = ((jsn) objArr[(i2 << 3) + i4]).a.c;
                            if (fdbq.f(jsd.a(jscVar, jte.C), true) && (jrnVar = (jrn) jsd.a(jscVar, jsa.l)) != null) {
                            }
                        }
                        j >>= 8;
                        i4++;
                    }
                    if (i != 8) {
                        break;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onShowTranslation(View view) {
        int i;
        jrn jrnVar;
        view.getClass();
        ied iedVar = ((AndroidComposeView) view).s;
        iedVar.h = 2;
        ctj ctjVarG = iedVar.g();
        Object[] objArr = ctjVarG.c;
        long[] jArr = ctjVarG.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = i2 - length;
                    int i4 = 0;
                    while (true) {
                        i = 8 - ((~i3) >>> 31);
                        if (i4 >= i) {
                            break;
                        }
                        if ((255 & j) < 128) {
                            jsc jscVar = ((jsn) objArr[(i2 << 3) + i4]).a.c;
                            if (fdbq.f(jsd.a(jscVar, jte.C), false) && (jrnVar = (jrn) jsd.a(jscVar, jsa.l)) != null) {
                            }
                        }
                        j >>= 8;
                        i4++;
                    }
                    if (i != 8) {
                        break;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }
}
