package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dlv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(hml hmlVar) {
        return (((Configuration) hmlVar.e(AndroidCompositionLocals_androidKt.a)).uiMode & 48) == 32;
    }
}
