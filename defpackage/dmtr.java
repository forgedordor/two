package defpackage;

import android.content.Context;
import android.os.Trace;
import android.view.View;
import androidx.camera.lifecycle.LifecycleCamera;
import androidx.camera.view.PreviewView;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmtr extends dmiz {
    private static final azg D;
    static final /* synthetic */ fdeh[] u;
    public static final ekrg v;
    public azg A;
    public final PreviewView B;
    public final vun C;
    private final Context E;
    private final ea F;
    private final dngc G;
    private bwg H;
    private bdr I;
    private fdkf J;
    private final fctc K;
    private final View L;
    private final View M;
    private final View N;
    private final View O;
    private final View P;
    private final fdcz Q;
    public final fdjx w;
    public final dnhb x;
    public final dmiv y;
    public final fdap z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fdbv fdbvVar = new fdbv(dmtr.class, "miniCameraMode", "getMiniCameraMode()Lcom/google/android/libraries/compose/cameragallery/ui/camera/CameraConfiguration$MiniCameraMode;", 0);
        int i = fdcj.a;
        u = new fdeh[]{fdbvVar};
        azg azgVar = azg.b;
        azgVar.getClass();
        D = azgVar;
        v = ekrg.c("com/google/android/libraries/compose/cameragallery/ui/camera/mini/MiniCameraViewHolder");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmtr(Context context, ea eaVar, final dmpx dmpxVar, dngc dngcVar, fdjx fdjxVar, Optional optional, dnhb dnhbVar, View view, dmiv dmivVar, fdap fdapVar) {
        super(view);
        this.E = context;
        this.F = eaVar;
        this.G = dngcVar;
        this.w = fdjxVar;
        this.x = dnhbVar;
        this.y = dmivVar;
        this.z = fdapVar;
        this.C = (vun) fdct.b(optional);
        this.K = fctd.a(new fdae() { // from class: dmtj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dmpx dmpxVar2 = dmpxVar;
                Context context2 = (Context) dmpxVar2.a.b();
                context2.getClass();
                Executor executor = (Executor) dmpxVar2.b.b();
                executor.getClass();
                ((eony) dmpxVar2.c.b()).getClass();
                Executor executor2 = (Executor) dmpxVar2.d.b();
                executor2.getClass();
                fdjx fdjxVar2 = (fdjx) dmpxVar2.e.b();
                fdjxVar2.getClass();
                Optional optional2 = (Optional) dmpxVar2.f.b();
                dndk dndkVar = (dndk) dmpxVar2.g.b();
                dndkVar.getClass();
                dolm dolmVar = (dolm) dmpxVar2.h.b();
                dolmVar.getClass();
                dmiv dmivVar2 = this.y;
                dmivVar2.getClass();
                return new dmpw(context2, executor, executor2, fdjxVar2, optional2, dndkVar, dolmVar, dmivVar2);
            }
        });
        this.A = D;
        View viewFindViewById = view.findViewById(R.id.open_fullscreen_camera_button);
        viewFindViewById.getClass();
        this.L = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.mini_camera_indicator);
        viewFindViewById2.getClass();
        this.M = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.mini_camera_indicator_overlay);
        viewFindViewById3.getClass();
        this.N = viewFindViewById3;
        PreviewView previewView = (PreviewView) view.findViewById(R.id.mini_camera_preview_view);
        previewView.d(2);
        this.B = previewView;
        View viewFindViewById4 = view.findViewById(R.id.flip_camera_button);
        viewFindViewById4.getClass();
        this.O = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.shutter_button);
        viewFindViewById5.getClass();
        this.P = viewFindViewById5;
        this.Q = new dmtp(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dmiz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(fcxy fcxyVar) throws Throwable {
        dmtm dmtmVar;
        if (fcxyVar instanceof dmtm) {
            dmtmVar = (dmtm) fcxyVar;
            int i = dmtmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmtmVar.c = i - Integer.MIN_VALUE;
            } else {
                dmtmVar = new dmtm(this, fcxyVar);
            }
        }
        Object objC = dmtmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmtmVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (!this.x.d(dngy.a)) {
                this.N.setOnClickListener(new View.OnClickListener() { // from class: dmtd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        dmtr dmtrVar = this.a;
                        fdil.d(dmtrVar.w, null, null, new dmtn(dmtrVar, null), 3);
                    }
                });
                return fctx.a;
            }
            if (this.H != null) {
                H(false);
                return fctx.a;
            }
            if (this.J == null) {
                bwg bwgVar = bwg.a;
                fdkf fdkfVarE = fdxs.e(bwf.a(this.E));
                this.J = fdkfVarE;
                if (fdkfVarE != null) {
                    dmtmVar.c = 1;
                    objC = fdkfVarE.c(dmtmVar);
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        bwg bwgVar2 = (bwg) objC;
        if (bwgVar2 != null) {
            this.J = null;
            bch bchVarB = new bce().b();
            bchVarB.a(this.B.a());
            azg azgVar = azg.a;
            azgVar.getClass();
            boolean zB = bwgVar2.b(azgVar);
            azg azgVar2 = azg.b;
            azgVar2.getClass();
            boolean zB2 = bwgVar2.b(azgVar2);
            if (zB2) {
                azgVar2.getClass();
                this.A = azgVar2;
                if (zB) {
                    final View view = this.O;
                    dmiu dmiuVarF = F();
                    view.setVisibility((dmiuVarF == null || !dmiuVarF.b) ? 8 : 0);
                    view.setOnClickListener(new View.OnClickListener() { // from class: dmti
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.view.View.OnClickListener
                        public final void onClick(final View view2) {
                            azg azgVar3;
                            View view3 = view;
                            view3.animate().rotationBy(-180.0f).setInterpolator(new lud()).withStartAction(new Runnable() { // from class: dmtk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ekrg ekrgVar = dmtr.v;
                                    view2.setEnabled(false);
                                }
                            }).withEndAction(new Runnable() { // from class: dmtl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ekrg ekrgVar = dmtr.v;
                                    view2.setEnabled(true);
                                }
                            });
                            dmtr dmtrVar = this;
                            azg azgVar4 = dmtrVar.A;
                            azg azgVar5 = azg.b;
                            if (fdbq.f(azgVar4, azgVar5)) {
                                azgVar3 = azg.a;
                                azgVar3.getClass();
                            } else {
                                azgVar5.getClass();
                                azgVar3 = azgVar5;
                            }
                            dmtrVar.A = azgVar3;
                            dmtrVar.H(true);
                            view3.announceForAccessibility(fdbq.f(dmtrVar.A, azgVar5) ? view3.getContext().getString(R.string.mini_camera_back_camera_announcement) : view3.getContext().getString(R.string.mini_camera_front_camera_announcement));
                        }
                    });
                } else if (!zB2) {
                    ((ekrd) v.i().h("com/google/android/libraries/compose/cameragallery/ui/camera/mini/MiniCameraViewHolder", "bindCamera", 152, "MiniCameraViewHolder.kt")).q("Error starting camera. No cameras detected.");
                    I(R.string.mini_camera_initialization_error_message);
                }
                this.H = bwgVar2;
                final fdap fdapVar = new fdap() { // from class: dmtf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        View view2 = (View) obj;
                        view2.getClass();
                        dmtr dmtrVar = this.a;
                        vun vunVar = dmtrVar.C;
                        if (vunVar != null) {
                            ((ains) vunVar.b.b()).c("Bugle.Compose.Gallery.Camera.FullscreenCameraOpens.Count");
                        }
                        dmtrVar.y.c.a(view2);
                        return fctx.a;
                    }
                };
                View view2 = this.L;
                dngc dngcVar = this.G;
                view2.setOnClickListener(dngcVar.a("MiniCameraViewHolder.FullScreenCameraButton#onClick", new View.OnClickListener() { // from class: dmtg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ekrg ekrgVar = dmtr.v;
                        fdapVar.invoke(view3);
                    }
                }));
                this.N.setOnClickListener(dngcVar.a("MiniCameraViewHolder.CameraIndicatorOverlay#onClick", new View.OnClickListener() { // from class: dmth
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ekrg ekrgVar = dmtr.v;
                        fdapVar.invoke(view3);
                    }
                }));
                this.P.setOnClickListener(new View.OnClickListener() { // from class: dmte
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        dmtr dmtrVar = this.a;
                        fdil.d(dmtrVar.w, null, null, new dmtq(dmtrVar, null), 3);
                    }
                });
                this.I = bchVarB;
                H(true);
            } else {
                if (zB) {
                    azgVar.getClass();
                    this.A = azgVar;
                }
                this.H = bwgVar2;
                final fdap fdapVar2 = new fdap() { // from class: dmtf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        View view22 = (View) obj;
                        view22.getClass();
                        dmtr dmtrVar = this.a;
                        vun vunVar = dmtrVar.C;
                        if (vunVar != null) {
                            ((ains) vunVar.b.b()).c("Bugle.Compose.Gallery.Camera.FullscreenCameraOpens.Count");
                        }
                        dmtrVar.y.c.a(view22);
                        return fctx.a;
                    }
                };
                View view22 = this.L;
                dngc dngcVar2 = this.G;
                view22.setOnClickListener(dngcVar2.a("MiniCameraViewHolder.FullScreenCameraButton#onClick", new View.OnClickListener() { // from class: dmtg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ekrg ekrgVar = dmtr.v;
                        fdapVar2.invoke(view3);
                    }
                }));
                this.N.setOnClickListener(dngcVar2.a("MiniCameraViewHolder.CameraIndicatorOverlay#onClick", new View.OnClickListener() { // from class: dmth
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ekrg ekrgVar = dmtr.v;
                        fdapVar2.invoke(view3);
                    }
                }));
                this.P.setOnClickListener(new View.OnClickListener() { // from class: dmte
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        dmtr dmtrVar = this.a;
                        fdil.d(dmtrVar.w, null, null, new dmtq(dmtrVar, null), 3);
                    }
                });
                this.I = bchVarB;
                H(true);
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmiz
    public final void D(dmiu dmiuVar) {
        this.Q.d(u[0], dmiuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmiz
    public final Object E() {
        fdkf fdkfVar = this.J;
        if (fdkfVar != null) {
            fdkfVar.t(null);
        }
        this.J = null;
        bwg bwgVar = this.H;
        if (bwgVar != null) {
            bwgVar.a();
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dmiu F() {
        return (dmiu) this.Q.c(u[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dmpw G() {
        return (dmpw) this.K.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void H(boolean z) {
        bdr bdrVar = null;
        if (!z) {
            bwg bwgVar = this.H;
            if (bwgVar == null) {
                fdbq.c("cameraProvider");
                bwgVar = null;
            }
            bdr bdrVar2 = this.I;
            if (bdrVar2 == null) {
                fdbq.c("cameraPreviewUseCase");
                bdrVar2 = null;
            }
            bdrVar2.getClass();
            for (Object obj : bwgVar.b.d.b()) {
                obj.getClass();
                if (((LifecycleCamera) obj).f(bdrVar2)) {
                    return;
                }
            }
        }
        bwg bwgVar2 = this.H;
        if (bwgVar2 == null) {
            fdbq.c("cameraProvider");
            bwgVar2 = null;
        }
        bwgVar2.a();
        bwg bwgVar3 = this.H;
        if (bwgVar3 == null) {
            fdbq.c("cameraProvider");
            bwgVar3 = null;
        }
        ea eaVar = this.F;
        azg azgVar = this.A;
        bdr[] bdrVarArr = new bdr[2];
        bdr bdrVar3 = this.I;
        if (bdrVar3 == null) {
            fdbq.c("cameraPreviewUseCase");
        } else {
            bdrVar = bdrVar3;
        }
        bdrVarArr[0] = bdrVar;
        bdrVarArr[1] = G().e;
        eaVar.getClass();
        azgVar.getClass();
        bwb bwbVar = bwgVar3.b;
        bdr[] bdrVarArr2 = (bdr[]) Arrays.copyOf(bdrVarArr, 2);
        bdrVarArr2.getClass();
        plm.a("CX:bindToLifecycle");
        try {
            bwbVar.e();
            bwbVar.b(1);
            bwb.d(bwbVar, eaVar, azgVar, new bbr(fcur.K(bdrVarArr2)));
        } finally {
            Trace.endSection();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void I(int i) {
        eg egVarG = this.F.G();
        if (egVarG != null) {
            dphh.b(egVarG, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(boolean z) {
        int i;
        bwg bwgVar;
        if (!z || (bwgVar = this.H) == null) {
            i = 8;
        } else {
            azg azgVar = azg.a;
            azgVar.getClass();
            if (bwgVar.b(azgVar)) {
                bwg bwgVar2 = this.H;
                if (bwgVar2 == null) {
                    fdbq.c("cameraProvider");
                    bwgVar2 = null;
                }
                azg azgVar2 = azg.b;
                azgVar2.getClass();
                if (bwgVar2.b(azgVar2)) {
                    i = 0;
                }
            }
        }
        this.O.setVisibility(i);
        View view = this.P;
        int i2 = true != z ? 8 : 0;
        view.setVisibility(i2);
        this.L.setVisibility(i2);
        View view2 = this.M;
        int i3 = true == z ? 8 : 0;
        view2.setVisibility(i3);
        this.N.setVisibility(i3);
    }
}
