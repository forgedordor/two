package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import androidx.preference.Preference;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.appsettings.SwipeActionPreference;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvbt {
    public final cvbp a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public Optional e = Optional.empty();
    public cvbc f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvbt(cvbp cvbpVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.a = cvbpVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(final int i, final int i2, int i3, int i4, int i5, int i6, int i7) {
        cvbp cvbpVar = this.a;
        SwipeActionPreference swipeActionPreference = (SwipeActionPreference) cvbpVar.a(cvbpVar.Y(i));
        swipeActionPreference.getClass();
        if (swipeActionPreference.U()) {
            cvbb cvbbVar = cvbb.ARCHIVE;
            swipeActionPreference.a = i2;
            swipeActionPreference.b = i3;
            swipeActionPreference.c = i4;
            swipeActionPreference.d = i5;
            swipeActionPreference.e = i6;
            swipeActionPreference.f = i7;
            swipeActionPreference.k(cvbbVar);
            swipeActionPreference.o = new ozb() { // from class: cvbr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
                @Override // defpackage.ozb
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final boolean a(Preference preference) {
                    cvbb cvbbVarB;
                    final cvbt cvbtVar = this.a;
                    if (!cvbtVar.e.isEmpty()) {
                        return true;
                    }
                    int i8 = i2;
                    int i9 = i;
                    cvbo cvboVar = (cvbo) cvbtVar.b.b();
                    cvbp cvbpVar2 = cvbtVar.a;
                    fcsu fcsuVar = cvboVar.a;
                    String strY = cvbpVar2.Y(i8);
                    Context context = (Context) fcsuVar.b();
                    context.getClass();
                    cvbm cvbmVar = (cvbm) cvboVar.b.b();
                    eigp eigpVar = (eigp) cvboVar.c.b();
                    eigpVar.getClass();
                    ains ainsVar = (ains) cvboVar.d.b();
                    ainsVar.getClass();
                    strY.getClass();
                    cvbn cvbnVar = new cvbn(context, cvbmVar, eigpVar, ainsVar, i9, strY);
                    cvbc cvbcVar = cvbtVar.f;
                    if (cvbcVar == null) {
                        cvbbVarB = cvbb.ARCHIVE;
                    } else if (i9 == R.string.swipe_left_key) {
                        cvbbVarB = cvbb.b(cvbcVar.c);
                        if (cvbbVarB == null) {
                            cvbbVarB = cvbb.ARCHIVE;
                        }
                    } else if (i9 != R.string.swipe_right_key || (cvbbVarB = cvbb.b(cvbcVar.d)) == null) {
                    }
                    cvbb[] cvbbVarArrD = cvbm.d();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= 4) {
                            break;
                        }
                        if (cvbbVarB == cvbbVarArrD[i10]) {
                            cvbnVar.d = i10;
                            break;
                        }
                        i10++;
                    }
                    cvbnVar.c();
                    cvbtVar.e = Optional.of(cvbnVar);
                    iv ivVar = cvbnVar.f;
                    if (ivVar == null) {
                        return true;
                    }
                    ivVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: cvbs
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            cvbtVar.e = Optional.empty();
                        }
                    });
                    return true;
                }
            };
        }
    }
}
