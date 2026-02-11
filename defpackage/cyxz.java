package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.conversation.draft.model.GalleryContent;
import com.google.android.apps.messaging.ui.mediapicker.c2o.content.AttachmentQueueState;
import com.google.android.apps.messaging.ui.mediapicker.c2o.gallery.Compose2oMessagePartDataConverter;
import com.google.android.apps.messaging.ui.mediapicker.c2o.gallery.FullscreenGalleryRecyclerView;
import com.google.android.apps.messaging.ui.mediapicker.c2o.gallery.GalleryBrowserActivity;
import com.google.android.apps.messaging.ui.mediapicker.c2o.gallery.data.GalleryContentItem;
import com.google.protobuf.contrib.android.ProtoParsers;
import defpackage.ehol;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyxz extends czay implements ehlg, eyhx, ehlc, ehnw, eifl, einn {
    private cyye a;
    private boolean ah;
    private Context d;
    private final lvn e = new lvn(this);
    private final eino ag = new eino();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public cyxz() {
        ecem.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlg
    public final Class F() {
        return cyye.class;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehnp, defpackage.ecdo, defpackage.ea
    public final View M(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.c.k();
        try {
            s(layoutInflater, viewGroup, bundle);
            cyye cyyeVarH = H();
            View viewInflate = layoutInflater.inflate(R.layout.full_screen_gallery_fragment, viewGroup, false);
            FullscreenGalleryRecyclerView fullscreenGalleryRecyclerView = (FullscreenGalleryRecyclerView) viewInflate.findViewById(R.id.full_screen_gallery_recycler_view);
            if (fullscreenGalleryRecyclerView.ab == null) {
                fullscreenGalleryRecyclerView.getContext();
                fullscreenGalleryRecyclerView.ab = new GridLayoutManager(fullscreenGalleryRecyclerView.ac);
                fullscreenGalleryRecyclerView.ao(fullscreenGalleryRecyclerView.ab);
            }
            fullscreenGalleryRecyclerView.al(cyyeVarH.u);
            fullscreenGalleryRecyclerView.v(new cyzm(cyyeVarH.k.getResources().getDimensionPixelSize(R.dimen.full_screen_recycler_view_padding)));
            vv vvVar = fullscreenGalleryRecyclerView.E;
            if (vvVar instanceof xz) {
                ((xz) vvVar).u();
            }
            ((ehac) cyyeVarH.h.b()).a(((czbg) cyyeVarH.i.b()).a(), cyyeVarH.q);
            if (((Boolean) cyzf.a.e()).booleanValue()) {
                cyyeVarH.l.av(true);
            }
            if (viewInflate == null) {
                cyyv.a(this, H());
            }
            eidc.q();
            return viewInflate;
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
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: H()Ljava/lang/Object; */
    /* JADX DEBUG: Possible override for method czay.a()V */
    @Override // defpackage.ehlg
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final cyye H() {
        cyye cyyeVar = this.a;
        if (cyyeVar == null) {
            throw new IllegalStateException("peer() called before initialized.");
        }
        if (this.ah) {
            throw new IllegalStateException("peer() called after destroyed.");
        }
        return cyyeVar;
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
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013b A[Catch: all -> 0x01e0, TryCatch #0 {all -> 0x01e0, blocks: (B:3:0x0012, B:5:0x001e, B:9:0x0031, B:11:0x0039, B:13:0x003f, B:15:0x0045, B:17:0x004f, B:19:0x0055, B:20:0x0063, B:24:0x00aa, B:26:0x00b0, B:28:0x00b4, B:30:0x00ba, B:32:0x00ce, B:33:0x0103, B:36:0x013b, B:38:0x0141, B:42:0x014f, B:43:0x0152, B:45:0x0158, B:46:0x015e, B:50:0x0165, B:52:0x016b, B:54:0x017d, B:56:0x018c, B:57:0x01c0, B:40:0x0147), top: B:67:0x0012, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015f  */
    @Override // defpackage.ehnp, defpackage.ecdo, defpackage.ea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void af(int i, int i2, Intent intent) {
        String path;
        Bundle extras;
        Uri uri;
        int i3 = i;
        eifp eifpVarF = this.c.f();
        try {
            aW(i, i2, intent);
            cyye cyyeVarH = H();
            if (cyyeVarH.a) {
                cyyeVarH.a = false;
                czav czavVar = (czav) cyyeVarH.g.b();
                if (i3 == 1400) {
                    if (i2 == -1 && intent != null) {
                        String stringExtra = intent.getStringExtra("photo_url");
                        if (stringExtra == null && (stringExtra = intent.getDataString()) == null && (extras = intent.getExtras()) != null && (uri = (Uri) extras.getParcelable("android.intent.extra.STREAM")) != null) {
                            stringExtra = uri.toString();
                        }
                        if (stringExtra != null) {
                            new czau(czavVar, Uri.parse(stringExtra), cyyeVarH).e(new Void[0]);
                        }
                    }
                    cogw cogwVar = czavVar.i;
                    emsp emspVar = emsp.EXTERNAL;
                    emsr emsrVar = emsr.EXPANDED;
                    cogwVar.f().toEpochMilli();
                    long j = czavVar.j;
                    emsh emshVar = emsh.UNKNOWN_CLOSING_SOURCE;
                    ekrd ekrdVar = (ekrd) aiqo.a.j();
                    ekrdVar.Z(eksk.MEDIUM);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/analytics/compose/ComposeNavigationEventLogger", "deprecatedLogScreenClosed", 121, "ComposeNavigationEventLogger.java")).I("ComposeNavigationEventLogger.deprecatedLogScreenClosed 1 %s, %s, %s", emspVar, emsrVar, Integer.valueOf(emshVar.h));
                }
            } else if (i3 != 130) {
                if (i3 != 130) {
                    czah czahVar = cyyeVarH.d;
                    File file = czahVar.s;
                    if (file != null && file.exists()) {
                        try {
                            if (!czahVar.s.delete()) {
                                cqca.f("Bugle", "GalleryCategoryPresenter: Failed to delete the shared image file");
                            }
                            czahVar.d();
                        } catch (Throwable th) {
                            cqca.f("Bugle", "GalleryCategoryPresenter: Failed to delete the shared image file");
                            czahVar.d();
                            throw th;
                        }
                    }
                } else if (i3 == 501 && i2 == -1 && intent.getData() != null) {
                    Uri uriA = daos.a(intent.getData(), batu.a());
                    czah czahVar2 = cyyeVarH.d;
                    elha elhaVar = elha.VIDEO_TRIMMER;
                    if (uriA != null) {
                        if (((Boolean) ccze.m.e()).booleanValue()) {
                            uii uiiVarO = GalleryContent.o();
                            uiiVarO.k(uriA);
                            uiiVarO.f("video/mp4");
                            ((uhu) uiiVarO).a = new Size(-1, -1);
                            uiiVarO.e(elhaVar);
                            uiiVarO.i(TimeUnit.MILLISECONDS.toSeconds(czahVar2.d.f().toEpochMilli()));
                            czahVar2.f(uiiVarO.l(), true, -1);
                        } else {
                            czahVar2.g(new GalleryContentItem(uriA, "video/mp4", -1, -1, elhaVar, TimeUnit.MILLISECONDS.toSeconds(czahVar2.d.f().toEpochMilli())), true);
                        }
                    }
                }
            } else if (i2 == -1) {
                final czah czahVar3 = cyyeVarH.d;
                Uri uri2 = czahVar3.q;
                if (uri2 != null && czahVar3.y != 0 && (path = uri2.getPath()) != null) {
                    String strB = ejwk.b(czahVar3.r);
                    if (((Boolean) ccze.m.e()).booleanValue()) {
                        List list = czahVar3.k;
                        uii uiiVarO2 = GalleryContent.o();
                        uiiVarO2.k(uri2);
                        uiiVarO2.f(strB);
                        ((uhu) uiiVarO2).a = new Size(-1, -1);
                        uiiVarO2.e(elha.DEVICE_CAMERA_APP);
                        uiiVarO2.i(TimeUnit.MILLISECONDS.toSeconds(czahVar3.d.f().toEpochMilli()));
                        list.add(uiiVarO2.l());
                    }
                    czahVar3.j.add(new GalleryContentItem(uri2, strB, -1, -1, elha.DEVICE_CAMERA_APP, TimeUnit.MILLISECONDS.toSeconds(czahVar3.d.f().toEpochMilli())));
                    MediaScannerConnection.scanFile(czahVar3.c, new String[]{path}, new String[]{strB}, new MediaScannerConnection.OnScanCompletedListener() { // from class: cyzv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                        public final void onScanCompleted(String str, Uri uri3) {
                            final czah czahVar4 = czahVar3;
                            cqdq.f(new Runnable() { // from class: czaf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    boolean zBooleanValue = ((Boolean) ccze.m.e()).booleanValue();
                                    czah czahVar5 = czahVar4;
                                    if (zBooleanValue) {
                                        Iterator it = czahVar5.k.iterator();
                                        while (it.hasNext()) {
                                            czahVar5.f((GalleryContent) it.next(), true, -1);
                                        }
                                    } else {
                                        Iterator it2 = czahVar5.j.iterator();
                                        while (it2.hasNext()) {
                                            czahVar5.g((GalleryContentItem) it2.next(), true);
                                        }
                                    }
                                    czahVar5.i.a(26);
                                    czahVar5.k.clear();
                                    czahVar5.j.clear();
                                }
                            });
                        }
                    });
                    czahVar3.d();
                }
            } else {
                i3 = 130;
                if (i3 != 130) {
                }
            }
            eifpVarF.close();
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.czay, defpackage.ecdo, defpackage.ea
    public final void ag(Activity activity) {
        this.c.k();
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
    @Override // defpackage.ecdo, defpackage.ea
    public final void ah(Menu menu, MenuInflater menuInflater) {
        super.ah(menu, menuInflater);
        H().m.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehnp, defpackage.ecdo, defpackage.ea
    public final void ap(View view, Bundle bundle) {
        this.c.k();
        try {
            einc.b(this).b = view;
            H();
            cyyv.a(this, H());
            bn(view, bundle);
            cyye cyyeVarH = H();
            fcsu fcsuVar = cyyeVarH.o;
            if (fcsuVar.b() == null || !((Boolean) cgwx.a.e()).booleanValue()) {
                cyyeVarH.a(new ejxr() { // from class: cyyd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return false;
                    }
                }, bundle);
            } else {
                ((ehac) cyyeVarH.h.b()).a(((egbf) fcsuVar.b()).a(cyyeVarH.n), new cyyp(cyyeVarH, bundle));
            }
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
    @Override // defpackage.ea
    public final void at(Bundle bundle) {
        Bundle bundle2 = this.m;
        boolean z = true;
        if (bundle2 != null && bundle2 != bundle) {
            z = false;
        }
        ejwl.m(z, "Cannot overwrite fragment arguments. See - http://go/tiktok/dev/dagger/fragmentpeers.md#argument");
        super.at(bundle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.czay
    protected final /* bridge */ /* synthetic */ ehok b() {
        return new ehof(this, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehlc
    @Deprecated
    public final Context bd() {
        if (this.d == null) {
            this.d = new ehnz(this, super.z());
        }
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehnp, defpackage.eifl
    public final eiik bf() {
        return this.c.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehnw
    public final Locale bg() {
        return ehnv.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehnp, defpackage.eifl
    public final void bh(eiik eiikVar, boolean z) {
        this.c.e(eiikVar, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehnp, defpackage.eifl
    public final void bi(eiik eiikVar) {
        this.c.b = eiikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x00cf */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2, types: [eieu] */
    @Override // defpackage.czay, defpackage.ehnp, defpackage.ea
    public final void g(Context context) {
        Context context2;
        ahkn ahknVar;
        ahng ahngVar;
        eyik eyikVar;
        eyik eyikVar2;
        eyik eyikVar3;
        eyik eyikVar4;
        eyik eyikVar5;
        eyik eyikVar6;
        ea eaVar;
        this.c.k();
        try {
            if (this.ah) {
                throw new IllegalStateException("A Fragment cannot be attached more than once. Instead, create a new Fragment instance.");
            }
            super.g(context);
            if (this.a == null) {
                try {
                    eieu eieuVarG = eiiy.g("com/google/android/apps/messaging/ui/mediapicker/c2o/gallery/AccountFullscreenGalleryFragment", EnergyProfile.EVCONNECTOR_TYPE_OTHER, cyxz.class, "CreateComponent");
                    try {
                        Object objBb = bb();
                        eieuVarG.close();
                        eieu eieuVarG2 = eiiy.g("com/google/android/apps/messaging/ui/mediapicker/c2o/gallery/AccountFullscreenGalleryFragment", 106, cyxz.class, "CreatePeer");
                        try {
                            context2 = (Context) ((ahhw) objBb).d.f.b();
                            ahknVar = ((ahhw) objBb).a;
                            ahngVar = ahknVar.b;
                            eyikVar = ahngVar.hh;
                            eyikVar2 = ((ahhw) objBb).dW;
                            eyikVar3 = ((ahhw) objBb).aE;
                            eyikVar4 = ((ahhw) objBb).g;
                            eyikVar5 = ((ahhw) objBb).dX;
                            eyikVar6 = ahknVar.aQ;
                            eaVar = (ea) ((eyig) ((ahhw) objBb).e).a;
                        } catch (Throwable th) {
                            th = th;
                            context = eieuVarG2;
                        }
                        try {
                            if (!(eaVar instanceof cyxz)) {
                                throw new IllegalStateException(a.M(eaVar, cyye.class));
                            }
                            cyxz cyxzVar = (cyxz) eaVar;
                            efwo efwoVar = (efwo) ((ahhw) objBb).b.b.b();
                            eyik eyikVar7 = ahknVar.a.pG;
                            Bundle bundleA = ((ahhw) objBb).a();
                            evrr evrrVar = (evrr) ahngVar.gp.b();
                            ejwl.b(bundleA.containsKey("TIKTOK_FRAGMENT_ARGUMENT"), "Proto @Argument for Fragment could not be found. @Arguments must be provided using the Fragment#create(MessageLite argument) overload.");
                            cyzl cyzlVar = (cyzl) ProtoParsers.f(bundleA, "TIKTOK_FRAGMENT_ARGUMENT", cyzl.a, evrrVar);
                            cyzlVar.getClass();
                            this.a = new cyye(context2, eyikVar, eyikVar2, eyikVar3, eyikVar4, eyikVar5, eyikVar6, cyxzVar, efwoVar, eyikVar7, cyzlVar);
                            eieuVarG2.close();
                            this.Z.c(new ehns(this.c, this.e));
                        } catch (Throwable th2) {
                            th = th2;
                            Throwable th3 = th;
                            try {
                                context.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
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
        this.c.k();
        try {
            LayoutInflater layoutInflaterAO = aO();
            LayoutInflater layoutInflaterCloneInContext = layoutInflaterAO.cloneInContext(new ehol.a(layoutInflaterAO, this));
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
    @Override // defpackage.ehnp, defpackage.ecdo, defpackage.ea
    public final void h(Bundle bundle) {
        this.c.k();
        try {
            aX(bundle);
            cyye cyyeVarH = H();
            GalleryBrowserActivity galleryBrowserActivity = cyyeVarH.k;
            if (((cyvb) galleryBrowserActivity).n == null) {
                ((cyvb) galleryBrowserActivity).n = new AttachmentQueueState(new Compose2oMessagePartDataConverter());
            }
            cyyeVarH.b = new cyzt(cyyeVarH.l);
            cyyeVarH.c = new cyyt(cyyeVarH);
            ((cyvb) galleryBrowserActivity).n.h(new cyyr(cyyeVarH));
            ((cyvb) galleryBrowserActivity).n.b = new cyyq(cyyeVarH);
            if (bundle != null) {
                cyyeVarH.a = bundle.getBoolean("is_external_gallery_launched", false);
            }
            if (!((Boolean) cyzf.a.e()).booleanValue()) {
                cyyeVarH.c();
            }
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
    @Override // defpackage.ehnp, defpackage.ecdo, defpackage.ea
    public final void i() {
        eifp eifpVarB = this.c.b();
        try {
            aZ();
            if (this.Q == null) {
                this.ag.c();
            }
            eifpVarB.close();
        } catch (Throwable th) {
            try {
                eifpVarB.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ecdo, defpackage.ea
    public final void j() {
        eifp eifpVarA = this.c.a();
        try {
            bc();
            this.ah = true;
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
    @Override // defpackage.ehnp, defpackage.ecdo, defpackage.ea
    public final void k(Bundle bundle) {
        this.c.k();
        try {
            bk(bundle);
            cyye cyyeVarH = H();
            bundle.putBoolean("is_external_gallery_launched", cyyeVarH.a);
            czah czahVar = cyyeVarH.d;
            bundle.putParcelable("media_uri", czahVar.q);
            int i = czahVar.y;
            int i2 = -1;
            if (i != 0) {
                i2 = (-1) + i;
            }
            bundle.putInt("media_type", i2);
            String str = czahVar.r;
            if (str != null) {
                bundle.putString("media_content_type", str);
            }
            File file = czahVar.s;
            bundle.putString("media_file", file == null ? null : file.getAbsolutePath());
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
    @Override // defpackage.einn
    public final eine p(einb einbVar) {
        return this.ag.a(einbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.einn
    public final void q(Class cls, eind eindVar) {
        this.ag.b(cls, eindVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.czay, defpackage.ea
    public final Context z() {
        if (super.z() == null) {
            return null;
        }
        return bd();
    }
}
