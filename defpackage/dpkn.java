package defpackage;

import android.R;
import android.app.Activity;
import android.view.ViewGroup;
import com.google.android.libraries.compose.ui.keyboard.detector.KeyboardDetectorViewInsetsListener;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpkn implements dpji {
    static final /* synthetic */ fdeh[] a;
    public static final /* synthetic */ int c = 0;
    public final eg b;
    private final dpkh d;
    private final fctc e;
    private final fdcz f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(dpkn.class, "state", "getState()Lcom/google/android/libraries/compose/ui/keyboard/detector/KeyboardDetectorViewStrategy$Companion$State;", 0);
        int i = fdcj.a;
        a = new fdeh[]{fdbvVar};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpkn(final Activity activity, dpkh dpkhVar) {
        activity.getClass();
        this.d = dpkhVar;
        if (!(activity instanceof eg)) {
            throw new IllegalStateException("Check failed.");
        }
        this.b = (eg) activity;
        this.e = fctd.a(new fdae() { // from class: dpki
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                int i = dpkn.c;
                return (ViewGroup) activity.findViewById(R.id.content);
            }
        });
        this.f = new dpkm(dpkk.a, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dpkl d() {
        return (dpkl) this.f.c(a[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(dpkl dpklVar) {
        this.f.d(a[0], dpklVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpji
    public final void a(dpje dpjeVar) {
        if (d() instanceof dpkj) {
            throw new IllegalStateException("Detector view was already attached");
        }
        dpku dpkuVar = new dpku(this.b);
        dpkuVar.setTag("KEYBOARD_DETECTION");
        dpkuVar.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        dngc dngcVar = (dngc) this.d.a.b();
        dngcVar.getClass();
        e(new dpkj(dpkuVar, new KeyboardDetectorViewInsetsListener(dngcVar, dpkuVar), dpjeVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpji
    public final void b() {
        if (!(d() instanceof dpkj)) {
            throw new IllegalStateException("Detector view wasn't attached");
        }
        e(dpkk.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ViewGroup c() {
        return (ViewGroup) this.e.a();
    }
}
