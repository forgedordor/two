package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.eyhq;
import j$.util.Optional;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwwm extends cwvo implements ehlg, eyhx, ehlc, ehnw, eifl {
    private cwwq b;
    private Context c;
    private final lvn d = new lvn(this);
    private boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public cwwm() {
        ecem.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlg
    public final Class F() {
        return cwwq.class;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x006b A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x0005, B:5:0x001d, B:7:0x002f, B:9:0x003d, B:10:0x006b), top: B:19:0x0005 }] */
    @Override // defpackage.ea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.a.k();
        try {
            q(layoutInflater, viewGroup, bundle);
            cwwq cwwqVarH = H();
            layoutInflater.getClass();
            eygg eyggVar = cwwqVarH.b;
            if (((Optional) eyggVar.b()).isPresent() && ((abdk) ((Optional) eyggVar.b()).get()).m()) {
                fcsu fcsuVar = cwwqVarH.c;
                if (((Optional) fcsuVar.b()).isPresent()) {
                    final abgm abgmVar = (abgm) ((Optional) fcsuVar.b()).get();
                    ((ehac) cwwqVarH.a.b()).a(new egys((egyt) cwwqVarH.d.b(), new eopk() { // from class: cwwp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eopk
                        public final eopy a(eopt eoptVar) {
                            return new eopy(abgmVar.b());
                        }
                    }, "ditto_satellite_mode_key"), cwwqVarH.e);
                }
            } else {
                cwwqVarH.b();
            }
            eidc.q();
            return null;
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea, defpackage.lvj
    public final lvc P() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void aA(boolean z) {
        if (z) {
            throw new IllegalArgumentException("Peered fragments cannot be retained, to avoid memory leaks. If you need a retained fragment, you should subclass Fragment directly. See http://go/tiktok-conformance-violations/FRAGMENT_SET_RETAIN_INSTANCE");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void aD(Intent intent) {
        if (ehlf.a(intent, z().getApplicationContext())) {
            eiid.n(intent);
        }
        aQ(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void aQ(Intent intent) {
        if (ehlf.a(intent, z().getApplicationContext())) {
            eiid.n(intent);
        }
        super.aQ(intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cwvo, defpackage.ea
    public final void ag(Activity activity) {
        this.a.k();
        try {
            super.ag(activity);
            eidc.q();
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cwvo
    protected final /* synthetic */ eyhj b() {
        return new ehog(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlc
    @Deprecated
    public final Context bd() {
        if (this.c == null) {
            this.c = new ehnz(this, super.z());
        }
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehno, defpackage.eifl
    public final eiik bf() {
        return this.a.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehnw
    public final Locale bg() {
        return ehnv.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehno, defpackage.eifl
    public final void bh(eiik eiikVar, boolean z) {
        this.a.e(eiikVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehno, defpackage.eifl
    public final void bi(eiik eiikVar) {
        this.a.b = eiikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: H()Ljava/lang/Object; */
    /* JADX DEBUG: Possible override for method cwvo.f()V */
    @Override // defpackage.ehlg
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final cwwq H() {
        cwwq cwwqVar = this.b;
        if (cwwqVar == null) {
            throw new IllegalStateException("peer() called before initialized.");
        }
        if (this.e) {
            throw new IllegalStateException("peer() called after destroyed.");
        }
        return cwwqVar;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.cwvo, defpackage.ehno, defpackage.ea
    public final void g(Context context) {
        this.a.k();
        try {
            if (this.e) {
                throw new IllegalStateException("A Fragment cannot be attached more than once. Instead, create a new Fragment instance.");
            }
            super.g(context);
            if (this.b == null) {
                try {
                    eieu eieuVarG = eiiy.g("com/google/android/apps/messaging/ui/conversationlist/ShareIntentTabletModeCheckFragment", 85, cwwm.class, "CreateComponent");
                    try {
                        Object objBb = bb();
                        eieuVarG.close();
                        eieu eieuVarG2 = eiiy.g("com/google/android/apps/messaging/ui/conversationlist/ShareIntentTabletModeCheckFragment", 90, cwwm.class, "CreatePeer");
                        try {
                            ea eaVar = (ea) ((eyig) ((ahib) objBb).d).a;
                            if (!(eaVar instanceof cwwm)) {
                                throw new IllegalStateException(a.M(eaVar, cwwq.class));
                            }
                            cwwm cwwmVar = (cwwm) eaVar;
                            eyik eyikVar = ((ahib) objBb).k;
                            ahhk ahhkVar = ((ahib) objBb).c;
                            eygg eyggVarA = eyie.a(ahhkVar.aJ);
                            eyik eyikVar2 = ((ahib) objBb).bi;
                            ahkn ahknVar = ((ahib) objBb).a;
                            this.b = new cwwq(cwwmVar, eyikVar, eyggVarA, eyikVar2, ahknVar.b.fg, ahhkVar.aF, ahknVar.dj);
                            eieuVarG2.close();
                            this.Z.c(new ehns(this.a, this.d));
                        } finally {
                        }
                    } finally {
                    }
                } catch (ClassCastException e) {
                    throw new IllegalStateException("Missing entry point. If you're in a test with explicit entry points specified in your @TestRoot, check that you're not missing the one for this class.", e);
                }
            }
            eidc.q();
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final LayoutInflater go(Bundle bundle) {
        this.a.k();
        try {
            LayoutInflater layoutInflaterAO = aO();
            LayoutInflater layoutInflaterCloneInContext = layoutInflaterAO.cloneInContext(new eyhq.a(layoutInflaterAO, this));
            LayoutInflater layoutInflaterCloneInContext2 = layoutInflaterCloneInContext.cloneInContext(new ehnz(this, layoutInflaterCloneInContext));
            eidc.q();
            return layoutInflaterCloneInContext2;
        } catch (Throwable th) {
            try {
                eidc.q();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ea
    public final void j() {
        eifp eifpVarA = this.a.a();
        try {
            p();
            this.e = true;
            eifpVarA.close();
        } catch (Throwable th) {
            try {
                eifpVarA.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cwvo, defpackage.ea
    public final Context z() {
        if (super.z() == null) {
            return null;
        }
        return bd();
    }
}
