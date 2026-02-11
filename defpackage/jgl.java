package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidComposeView;
import com.google.android.apps.messaging.R;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class jgl extends ViewGroup {
    private WeakReference a;
    private IBinder b;
    private hna c;
    private hnb d;
    private fdae e;
    private boolean f;
    private boolean g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jgl(Context context) {
        this(context, null, 0, 6, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a() {
        if (this.f) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:128:0x0028 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:138:0x0206 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:142:0x01c1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:144:0x01c1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:147:0x0201 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x002f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046 A[Catch: all -> 0x0217, TryCatch #1 {all -> 0x0217, blocks: (B:5:0x0006, B:7:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x001d, B:15:0x002a, B:18:0x0031, B:20:0x0035, B:22:0x003d, B:26:0x0046, B:28:0x004c, B:29:0x0057, B:30:0x005c, B:32:0x0060, B:35:0x006c, B:36:0x0074, B:38:0x007a, B:42:0x00b5, B:39:0x00af, B:41:0x00b3, B:43:0x00b9, B:44:0x00c0, B:45:0x00c1, B:47:0x00da, B:48:0x00f9, B:50:0x0102, B:51:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010a, B:57:0x0110, B:59:0x0118, B:63:0x0121, B:64:0x0133, B:66:0x013e, B:69:0x0144, B:70:0x0158, B:72:0x0167, B:74:0x0177, B:75:0x017d, B:77:0x0185, B:78:0x018a, B:80:0x019b, B:82:0x01a6, B:84:0x01aa, B:88:0x01ba, B:92:0x01c3, B:94:0x01c7, B:96:0x01cd, B:115:0x0206, B:97:0x01d3, B:99:0x01d8, B:101:0x01dc, B:103:0x01e4, B:105:0x01e9, B:109:0x01f1, B:111:0x01fa, B:112:0x01fd, B:113:0x0201, B:116:0x020b, B:117:0x020e, B:81:0x01a3, B:118:0x0212, B:60:0x011b, B:49:0x00fa), top: B:127:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0121 A[Catch: all -> 0x0217, TryCatch #1 {all -> 0x0217, blocks: (B:5:0x0006, B:7:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x001d, B:15:0x002a, B:18:0x0031, B:20:0x0035, B:22:0x003d, B:26:0x0046, B:28:0x004c, B:29:0x0057, B:30:0x005c, B:32:0x0060, B:35:0x006c, B:36:0x0074, B:38:0x007a, B:42:0x00b5, B:39:0x00af, B:41:0x00b3, B:43:0x00b9, B:44:0x00c0, B:45:0x00c1, B:47:0x00da, B:48:0x00f9, B:50:0x0102, B:51:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010a, B:57:0x0110, B:59:0x0118, B:63:0x0121, B:64:0x0133, B:66:0x013e, B:69:0x0144, B:70:0x0158, B:72:0x0167, B:74:0x0177, B:75:0x017d, B:77:0x0185, B:78:0x018a, B:80:0x019b, B:82:0x01a6, B:84:0x01aa, B:88:0x01ba, B:92:0x01c3, B:94:0x01c7, B:96:0x01cd, B:115:0x0206, B:97:0x01d3, B:99:0x01d8, B:101:0x01dc, B:103:0x01e4, B:105:0x01e9, B:109:0x01f1, B:111:0x01fa, B:112:0x01fd, B:113:0x0201, B:116:0x020b, B:117:0x020e, B:81:0x01a3, B:118:0x0212, B:60:0x011b, B:49:0x00fa), top: B:127:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013e A[Catch: all -> 0x0217, TryCatch #1 {all -> 0x0217, blocks: (B:5:0x0006, B:7:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x001d, B:15:0x002a, B:18:0x0031, B:20:0x0035, B:22:0x003d, B:26:0x0046, B:28:0x004c, B:29:0x0057, B:30:0x005c, B:32:0x0060, B:35:0x006c, B:36:0x0074, B:38:0x007a, B:42:0x00b5, B:39:0x00af, B:41:0x00b3, B:43:0x00b9, B:44:0x00c0, B:45:0x00c1, B:47:0x00da, B:48:0x00f9, B:50:0x0102, B:51:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010a, B:57:0x0110, B:59:0x0118, B:63:0x0121, B:64:0x0133, B:66:0x013e, B:69:0x0144, B:70:0x0158, B:72:0x0167, B:74:0x0177, B:75:0x017d, B:77:0x0185, B:78:0x018a, B:80:0x019b, B:82:0x01a6, B:84:0x01aa, B:88:0x01ba, B:92:0x01c3, B:94:0x01c7, B:96:0x01cd, B:115:0x0206, B:97:0x01d3, B:99:0x01d8, B:101:0x01dc, B:103:0x01e4, B:105:0x01e9, B:109:0x01f1, B:111:0x01fa, B:112:0x01fd, B:113:0x0201, B:116:0x020b, B:117:0x020e, B:81:0x01a3, B:118:0x0212, B:60:0x011b, B:49:0x00fa), top: B:127:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0144 A[Catch: all -> 0x0217, TryCatch #1 {all -> 0x0217, blocks: (B:5:0x0006, B:7:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x001d, B:15:0x002a, B:18:0x0031, B:20:0x0035, B:22:0x003d, B:26:0x0046, B:28:0x004c, B:29:0x0057, B:30:0x005c, B:32:0x0060, B:35:0x006c, B:36:0x0074, B:38:0x007a, B:42:0x00b5, B:39:0x00af, B:41:0x00b3, B:43:0x00b9, B:44:0x00c0, B:45:0x00c1, B:47:0x00da, B:48:0x00f9, B:50:0x0102, B:51:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010a, B:57:0x0110, B:59:0x0118, B:63:0x0121, B:64:0x0133, B:66:0x013e, B:69:0x0144, B:70:0x0158, B:72:0x0167, B:74:0x0177, B:75:0x017d, B:77:0x0185, B:78:0x018a, B:80:0x019b, B:82:0x01a6, B:84:0x01aa, B:88:0x01ba, B:92:0x01c3, B:94:0x01c7, B:96:0x01cd, B:115:0x0206, B:97:0x01d3, B:99:0x01d8, B:101:0x01dc, B:103:0x01e4, B:105:0x01e9, B:109:0x01f1, B:111:0x01fa, B:112:0x01fd, B:113:0x0201, B:116:0x020b, B:117:0x020e, B:81:0x01a3, B:118:0x0212, B:60:0x011b, B:49:0x00fa), top: B:127:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0167 A[Catch: all -> 0x0217, TryCatch #1 {all -> 0x0217, blocks: (B:5:0x0006, B:7:0x000d, B:9:0x0013, B:11:0x0019, B:13:0x001d, B:15:0x002a, B:18:0x0031, B:20:0x0035, B:22:0x003d, B:26:0x0046, B:28:0x004c, B:29:0x0057, B:30:0x005c, B:32:0x0060, B:35:0x006c, B:36:0x0074, B:38:0x007a, B:42:0x00b5, B:39:0x00af, B:41:0x00b3, B:43:0x00b9, B:44:0x00c0, B:45:0x00c1, B:47:0x00da, B:48:0x00f9, B:50:0x0102, B:51:0x0103, B:53:0x0108, B:54:0x0109, B:55:0x010a, B:57:0x0110, B:59:0x0118, B:63:0x0121, B:64:0x0133, B:66:0x013e, B:69:0x0144, B:70:0x0158, B:72:0x0167, B:74:0x0177, B:75:0x017d, B:77:0x0185, B:78:0x018a, B:80:0x019b, B:82:0x01a6, B:84:0x01aa, B:88:0x01ba, B:92:0x01c3, B:94:0x01c7, B:96:0x01cd, B:115:0x0206, B:97:0x01d3, B:99:0x01d8, B:101:0x01dc, B:103:0x01e4, B:105:0x01e9, B:109:0x01f1, B:111:0x01fa, B:112:0x01fd, B:113:0x0201, B:116:0x020b, B:117:0x020e, B:81:0x01a3, B:118:0x0212, B:60:0x011b, B:49:0x00fa), top: B:127:0x0006 }] */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.view.View, java.lang.Object, jgl] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [icr] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [icr] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [hum] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [hum] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        AndroidComposeView androidComposeView;
        jpw jpwVar;
        hnb hnbVar;
        if (this.c == null) {
            try {
                this.f = true;
                hnb hnbVar2 = this.d;
                if (hnbVar2 == null) {
                    hnb hnbVarA = jpq.a(this);
                    if (hnbVarA == null) {
                        Object parent = getParent();
                        hnbVarA = hnbVarA;
                        while (hnbVarA == null && (parent instanceof View)) {
                            View view = (View) parent;
                            hnb hnbVarA2 = jpq.a(view);
                            parent = view.getParent();
                            hnbVarA = hnbVarA2;
                        }
                    }
                    if (hnbVarA != null) {
                        k(hnbVarA);
                        hnbVar2 = hnbVarA;
                    } else {
                        hnbVar2 = null;
                    }
                    if (hnbVar2 == null) {
                        WeakReference weakReference = this.a;
                        if (weakReference == null || (hnbVar = (hnb) weakReference.get()) == null) {
                            hnbVar2 = null;
                            if (hnbVar2 == null) {
                                if (!isAttachedToWindow()) {
                                    itw.d(a.h(this, "Cannot locate windowRecomposer; View ", " is not attached to a window"));
                                }
                                Object parent2 = getParent();
                                View view2 = this;
                                while (parent2 instanceof View) {
                                    View view3 = (View) parent2;
                                    if (view3.getId() == 16908290) {
                                        break;
                                    }
                                    view2 = view3;
                                    parent2 = view3.getParent();
                                }
                                hnb hnbVarA3 = jpq.a(view2);
                                if (hnbVarA3 == null) {
                                    AtomicReference atomicReference = jpi.a;
                                    hqq hqqVarA = ((jpf) jpi.a.get()).a(view2);
                                    jpq.b(view2, hqqVarA);
                                    fdlj fdljVar = fdlj.a;
                                    Handler handler = view2.getHandler();
                                    int i = fdnn.a;
                                    view2.addOnAttachStateChangeListener(new jpg(fdil.d(fdljVar, new fdnl(handler, "windowRecomposer cleanup").b, null, new jph(hqqVarA, view2, null), 2)));
                                    hnbVar2 = hqqVarA;
                                } else {
                                    if (!(hnbVarA3 instanceof hqq)) {
                                        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                                    }
                                    hnbVar2 = (hqq) hnbVarA3;
                                }
                                k(hnbVar2);
                            }
                        } else {
                            boolean zL = l(hnbVar);
                            hnbVar2 = hnbVar;
                            if (true != zL) {
                            }
                            if (hnbVar2 == null) {
                            }
                        }
                    }
                }
                hxd hxdVar = new hxd(-656146368, true, new jgk(this));
                ViewGroup.LayoutParams layoutParams = jpy.a;
                AtomicBoolean atomicBoolean = jna.a;
                if (jna.a.compareAndSet(false, true)) {
                    fdoa fdoaVarA = fdod.a(1, 0, 6);
                    fctc fctcVar = jkj.a;
                    fdil.d(fdjy.b(jkh.a()), null, null, new jmy(fdoaVarA, null), 3);
                    jmz jmzVar = new jmz(fdoaVarA);
                    synchronized (hzt.c) {
                        hzt.h = fcva.ai(hzt.h, jmzVar);
                    }
                    hzt.r();
                }
                if (getChildCount() > 0) {
                    View childAt = getChildAt(0);
                    androidComposeView = childAt instanceof AndroidComposeView ? (AndroidComposeView) childAt : null;
                    if (androidComposeView == null) {
                        androidComposeView = new AndroidComposeView(getContext(), hnbVar2.d());
                        addView(androidComposeView, jpy.a);
                    }
                    Object tag = androidComposeView.getTag(R.id.wrapped_composition_tag);
                    jpwVar = !(tag instanceof jpw) ? (jpw) tag : null;
                    if (jpwVar == null) {
                        jpwVar = new jpw(androidComposeView, new hne(hnbVar2, new jgi(androidComposeView.n)));
                        androidComposeView.setTag(R.id.wrapped_composition_tag, jpwVar);
                    }
                    jpwVar.b(hxdVar);
                    if (!fdbq.f(androidComposeView.j, hnbVar2.d())) {
                        androidComposeView.j = hnbVar2.d();
                        jbf jbfVar = androidComposeView.n.v.f;
                        if (jbfVar instanceof ith) {
                            ((ith) jbfVar).r();
                        }
                        if (!jbfVar.D().C) {
                            itw.d("visitSubtreeIf called on an unattached node");
                        }
                        hum humVar = new hum(new icr[16]);
                        icr icrVar = jbfVar.D().w;
                        if (icrVar == null) {
                            jbg.j(humVar, jbfVar.D());
                        } else {
                            humVar.n(icrVar);
                        }
                        while (true) {
                            int i2 = humVar.b;
                            if (i2 == 0) {
                                break;
                            }
                            icr icrVar2 = (icr) humVar.c(i2 - 1);
                            if ((icrVar2.u & 16) != 0) {
                                for (icr icrVar3 = icrVar2; icrVar3 != null; icrVar3 = icrVar3.w) {
                                    if ((icrVar3.t & 16) != 0) {
                                        ?? humVar2 = 0;
                                        jbi jbiVarA = icrVar3;
                                        while (jbiVarA != 0) {
                                            if (jbiVarA instanceof jfv) {
                                                jfv jfvVar = (jfv) jbiVarA;
                                                if (jfvVar instanceof ith) {
                                                    ((ith) jfvVar).r();
                                                }
                                            } else if ((jbiVarA.t & 16) != 0 && (jbiVarA instanceof jbi)) {
                                                icr icrVar4 = jbiVarA.E;
                                                int i3 = 0;
                                                jbiVarA = jbiVarA;
                                                humVar2 = humVar2;
                                                while (icrVar4 != null) {
                                                    if ((icrVar4.t & 16) != 0) {
                                                        i3++;
                                                        humVar2 = humVar2;
                                                        if (i3 == 1) {
                                                            jbiVarA = icrVar4;
                                                        } else {
                                                            if (humVar2 == 0) {
                                                                humVar2 = new hum(new icr[16]);
                                                            }
                                                            if (jbiVarA != 0) {
                                                                humVar2.n(jbiVarA);
                                                            }
                                                            humVar2.n(icrVar4);
                                                            jbiVarA = 0;
                                                        }
                                                    }
                                                    icrVar4 = icrVar4.w;
                                                    jbiVarA = jbiVarA;
                                                    humVar2 = humVar2;
                                                }
                                                if (i3 != 1) {
                                                }
                                            }
                                            jbiVarA = jbg.a(humVar2);
                                        }
                                    }
                                }
                            }
                            jbg.j(humVar, icrVar2);
                        }
                    }
                    this.c = jpwVar;
                }
                removeAllViews();
                if (androidComposeView == null) {
                }
                Object tag2 = androidComposeView.getTag(R.id.wrapped_composition_tag);
                if (!(tag2 instanceof jpw)) {
                }
                if (jpwVar == null) {
                }
                jpwVar.b(hxdVar);
                if (!fdbq.f(androidComposeView.j, hnbVar2.d())) {
                }
                this.c = jpwVar;
            } finally {
                this.f = false;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(hnb hnbVar) {
        if (true != l(hnbVar)) {
            hnbVar = null;
        }
        if (hnbVar != null) {
            this.a = new WeakReference(hnbVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean l(hnb hnbVar) {
        return !(hnbVar instanceof hqq) || ((hqj) ((hqq) hnbVar).q.c()).compareTo(hqj.b) > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void addView(View view) {
        a();
        super.addView(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        a();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public abstract void b(hml hmlVar, int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean d() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        if (this.d == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        hna hnaVar = this.c;
        if (hnaVar != null) {
            hnaVar.d();
        }
        this.c = null;
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void g(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void h(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(childAt.getMeasuredWidth() + getPaddingLeft() + getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(hnb hnbVar) {
        if (this.d != hnbVar) {
            this.d = hnbVar;
            if (hnbVar != null) {
                this.a = null;
            }
            hna hnaVar = this.c;
            if (hnaVar != null) {
                hnaVar.d();
                this.c = null;
                if (isAttachedToWindow()) {
                    c();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.g || super.isTransitionGroup();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        fdae jopVar;
        fdae fdaeVar = this.e;
        if (fdaeVar != null) {
            fdaeVar.invoke();
        }
        if (isAttachedToWindow()) {
            lvj lvjVarA = lxr.a(this);
            if (lvjVarA == null) {
                itw.b(a.h(this, "View tree for ", " has no ViewTreeLifecycleOwner"));
                throw new fcta();
            }
            jopVar = jot.a(this, lvjVarA.P());
        } else {
            fdci fdciVar = new fdci();
            joq joqVar = new joq(this, fdciVar);
            addOnAttachStateChangeListener(joqVar);
            fdciVar.a = new joo(this, joqVar);
            jopVar = new jop(fdciVar);
        }
        this.e = jopVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        IBinder windowToken = getWindowToken();
        if (this.b != windowToken) {
            this.b = windowToken;
            this.a = null;
        }
        if (d()) {
            c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g(z, i, i2, i3, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        c();
        h(i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.g = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public jgl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public jgl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        jon jonVar = new jon(this);
        addOnAttachStateChangeListener(jonVar);
        jol jolVar = new jol(this);
        ljc.a(this).a.add(jolVar);
        this.e = new jom(this, jonVar, jolVar);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        a();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    protected final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        a();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        a();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        a();
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        a();
        super.addView(view, layoutParams);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000a: CONSTRUCTOR 
      (r1v0 android.content.Context)
      (wrap:android.util.AttributeSet:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null android.util.AttributeSet) : (r2v0 android.util.AttributeSet))
      (wrap:int:?: TERNARY null = ((wrap:int:0x0005: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r3v0 int))
     A[MD:(android.content.Context, android.util.AttributeSet, int):void (m)] (LINE:12) call: jgl.<init>(android.content.Context, android.util.AttributeSet, int):void type: THIS */
    public /* synthetic */ jgl(Context context, AttributeSet attributeSet, int i, int i2, fdbk fdbkVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
