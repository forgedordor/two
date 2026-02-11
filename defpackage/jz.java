package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.support.v7.app.AppCompatViewInflater;
import android.support.v7.view.menu.ExpandedMenuView;
import android.support.v7.widget.ActionBarContextView;
import android.support.v7.widget.AppCompatImageButton;
import android.support.v7.widget.AppCompatImageView;
import android.support.v7.widget.ContentFrameLayout;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jz extends je implements LayoutInflater.Factory2, oa {
    private static final cvw N = new cvw();
    private static final int[] O = {R.attr.windowBackground};
    public static final boolean i = !"robolectric".equals(Build.FINGERPRINT);
    boolean A;
    boolean B;
    boolean C;
    boolean D;
    public jx E;
    public boolean F;
    boolean G;
    public Configuration H;
    public int I;
    boolean J;
    int K;
    public Rect L;
    public Rect M;
    private CharSequence P;
    private jm Q;
    private jy R;
    private TextView S;
    private boolean T;
    private boolean U;
    private boolean V;
    private jx[] W;
    private boolean X;
    private boolean Y;
    private int Z;
    private int aa;
    private boolean ab;
    private ju ac;
    private ju ad;
    private boolean af;
    private AppCompatViewInflater ag;
    private OnBackInvokedDispatcher ah;
    private OnBackInvokedCallback ai;
    final Object j;
    final Context k;
    public Window l;
    public jr m;
    final iz n;
    im o;
    MenuInflater p;
    public ss q;
    nb r;
    ActionBarContextView s;
    public PopupWindow t;
    public Runnable u;
    public boolean x;
    ViewGroup y;
    boolean z;
    lfn v = null;
    public boolean w = true;
    private final Runnable ae = new jf(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jz(Context context, Window window, iz izVar, Object obj) {
        iy iyVar = null;
        this.Z = -100;
        this.k = context;
        this.n = izVar;
        this.j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof iy)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        iyVar = (iy) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (iyVar != null) {
                this.Z = ((jz) iyVar.l()).Z;
            }
        }
        if (this.Z == -100) {
            cvw cvwVar = N;
            Integer num = (Integer) cvwVar.get(this.j.getClass().getName());
            if (num != null) {
                this.Z = num.intValue();
                cvwVar.remove(this.j.getClass().getName());
            }
        }
        if (window != null) {
            U(window);
        }
        qu.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ju S(Context context) {
        if (this.ad == null) {
            this.ad = new js(this, context);
        }
        return this.ad;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ju T(Context context) {
        if (this.ac == null) {
            if (kn.a == null) {
                Context applicationContext = context.getApplicationContext();
                kn.a = new kn(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.ac = new jv(this, kn.a);
        }
        return this.ac;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void U(Window window) {
        if (this.l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof jr) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        jr jrVar = new jr(this, callback);
        this.m = jrVar;
        window.setCallback(jrVar);
        yx yxVarK = yx.k(this.k, null, O);
        Drawable drawableI = yxVarK.i(0);
        if (drawableI != null) {
            window.setBackgroundDrawable(drawableI);
        }
        yxVarK.o();
        this.l = window;
        if (Build.VERSION.SDK_INT < 33 || this.ah != null) {
            return;
        }
        Object obj = this.j;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.ah = activity.getOnBackInvokedDispatcher();
            } else {
                this.ah = null;
            }
        }
        I();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void V() {
        if (this.l == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                U(((Activity) obj).getWindow());
            }
        }
        if (this.l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void W(int i2) {
        this.K = (1 << i2) | this.K;
        if (this.J) {
            return;
        }
        View decorView = this.l.getDecorView();
        Runnable runnable = this.ae;
        int[] iArr = ley.a;
        decorView.postOnAnimation(runnable);
        this.J = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void X(jx jxVar, KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        if (jxVar.m || this.G) {
            return;
        }
        int i3 = jxVar.a;
        if (i3 == 0 && (this.k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackX = x();
        if (callbackX != null && !callbackX.onMenuOpened(i3, jxVar.h)) {
            C(jxVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager == null || !M(jxVar, keyEvent)) {
            return;
        }
        ViewGroup viewGroup = jxVar.e;
        if (viewGroup != null && !jxVar.n) {
            View view = jxVar.g;
            if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                i2 = -1;
            }
            jxVar.l = false;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
            layoutParams2.gravity = jxVar.c;
            layoutParams2.windowAnimations = jxVar.d;
            windowManager.addView(jxVar.e, layoutParams2);
            jxVar.m = true;
            if (i3 != 0) {
                I();
                return;
            }
            return;
        }
        if (viewGroup == null) {
            Context contextU = u();
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = contextU.getResources().newTheme();
            themeNewTheme.setTo(contextU.getTheme());
            themeNewTheme.resolveAttribute(com.google.android.apps.messaging.R.attr.actionBarPopupTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            themeNewTheme.resolveAttribute(com.google.android.apps.messaging.R.attr.panelMenuListTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            } else {
                themeNewTheme.applyStyle(com.google.android.apps.messaging.R.style.Theme_AppCompat_CompactMenu, true);
            }
            aer aerVar = new aer(contextU, 0);
            aerVar.getTheme().setTo(themeNewTheme);
            jxVar.j = aerVar;
            TypedArray typedArrayObtainStyledAttributes = aerVar.obtainStyledAttributes(kt.k);
            jxVar.b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
            jxVar.d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            typedArrayObtainStyledAttributes.recycle();
            jxVar.e = new jw(this, jxVar.j);
            jxVar.c = 81;
            if (jxVar.e == null) {
                return;
            }
        } else if (jxVar.n && viewGroup.getChildCount() > 0) {
            jxVar.e.removeAllViews();
        }
        View view2 = jxVar.g;
        if (view2 == null) {
            if (jxVar.h != null) {
                if (this.R == null) {
                    this.R = new jy(this);
                }
                jy jyVar = this.R;
                if (jxVar.i == null) {
                    jxVar.i = new ny(jxVar.j);
                    ny nyVar = jxVar.i;
                    nyVar.e = jyVar;
                    jxVar.h.g(nyVar);
                }
                ny nyVar2 = jxVar.i;
                ViewGroup viewGroup2 = jxVar.e;
                if (nyVar2.d == null) {
                    nyVar2.d = (ExpandedMenuView) nyVar2.b.inflate(com.google.android.apps.messaging.R.layout.abc_expanded_menu_layout, viewGroup2, false);
                    if (nyVar2.f == null) {
                        nyVar2.f = new nx(nyVar2);
                    }
                    nyVar2.d.setAdapter((ListAdapter) nyVar2.f);
                    nyVar2.d.setOnItemClickListener(nyVar2);
                }
                jxVar.f = nyVar2.d;
                if (jxVar.f != null) {
                }
            }
            jxVar.n = true;
            return;
        }
        jxVar.f = view2;
        if (jxVar.f != null && (jxVar.g != null || jxVar.i.k().getCount() > 0)) {
            ViewGroup.LayoutParams layoutParams3 = jxVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            jxVar.e.setBackgroundResource(jxVar.b);
            ViewParent parent = jxVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(jxVar.f);
            }
            jxVar.e.addView(jxVar.f, layoutParams3);
            if (!jxVar.f.hasFocus()) {
                jxVar.f.requestFocus();
            }
        }
        jxVar.n = true;
        return;
        i2 = -2;
        jxVar.l = false;
        WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
        layoutParams22.gravity = jxVar.c;
        layoutParams22.windowAnimations = jxVar.d;
        windowManager.addView(jxVar.e, layoutParams22);
        jxVar.m = true;
        if (i3 != 0) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Y() {
        if (this.x) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Z(boolean z) throws PackageManager.NameNotFoundException {
        R(z, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void A(int i2, jx jxVar, Menu menu) {
        if (menu == null) {
            menu = jxVar.h;
        }
        if (jxVar.m && !this.G) {
            jr jrVar = this.m;
            Window.Callback callback = this.l.getCallback();
            try {
                jrVar.b = true;
                callback.onPanelClosed(i2, menu);
            } finally {
                jrVar.b = false;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void B(oc ocVar) {
        if (this.V) {
            return;
        }
        this.V = true;
        this.q.a();
        Window.Callback callbackX = x();
        if (callbackX != null && !this.G) {
            callbackX.onPanelClosed(108, ocVar);
        }
        this.V = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void C(jx jxVar, boolean z) {
        ViewGroup viewGroup;
        ss ssVar;
        if (z && jxVar.a == 0 && (ssVar = this.q) != null && ssVar.s()) {
            B(jxVar.h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager != null && jxVar.m && (viewGroup = jxVar.e) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                A(jxVar.a, jxVar, null);
            }
        }
        jxVar.k = false;
        jxVar.l = false;
        jxVar.m = false;
        jxVar.f = null;
        jxVar.n = true;
        if (this.E == jxVar) {
            this.E = null;
        }
        if (jxVar.a == 0) {
            I();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void D(int i2) {
        jx jxVarP = P(i2);
        if (jxVarP.h != null) {
            Bundle bundle = new Bundle();
            jxVarP.h.o(bundle);
            if (bundle.size() > 0) {
                jxVarP.p = bundle;
            }
            jxVarP.h.s();
            jxVarP.h.clear();
        }
        jxVarP.o = true;
        jxVarP.n = true;
        if ((i2 == 108 || i2 == 0) && this.q != null) {
            jx jxVarP2 = P(0);
            jxVarP2.k = false;
            M(jxVarP2, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void E() {
        lfn lfnVar = this.v;
        if (lfnVar != null) {
            lfnVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void F() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        if (this.x) {
            return;
        }
        Context aerVar = this.k;
        TypedArray typedArrayObtainStyledAttributes = aerVar.obtainStyledAttributes(kt.k);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            r(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            r(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            r(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            r(10);
        }
        this.C = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        V();
        this.l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(aerVar);
        if (this.D) {
            viewGroup = this.B ? (ViewGroup) layoutInflaterFrom.inflate(com.google.android.apps.messaging.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.google.android.apps.messaging.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.C) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.google.android.apps.messaging.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.A = false;
            this.z = false;
        } else if (this.z) {
            TypedValue typedValue = new TypedValue();
            aerVar.getTheme().resolveAttribute(com.google.android.apps.messaging.R.attr.actionBarTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                aerVar = new aer(aerVar, typedValue.resourceId);
            }
            viewGroup = (ViewGroup) LayoutInflater.from(aerVar).inflate(com.google.android.apps.messaging.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ss ssVar = (ss) viewGroup.findViewById(com.google.android.apps.messaging.R.id.decor_content_parent);
            this.q = ssVar;
            ssVar.n(x());
            if (this.A) {
                this.q.c(109);
            }
            if (this.T) {
                this.q.c(2);
            }
            if (this.U) {
                this.q.c(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.z + ", windowActionBarOverlay: " + this.A + ", android:windowIsFloating: " + this.C + ", windowActionModeOverlay: " + this.B + ", windowNoTitle: " + this.D + " }");
        }
        jg jgVar = new jg(this);
        int[] iArr = ley.a;
        len.k(viewGroup, jgVar);
        if (this.q == null) {
            this.S = (TextView) viewGroup.findViewById(com.google.android.apps.messaging.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.google.android.apps.messaging.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.l.setContentView(viewGroup);
        contentFrameLayout.i = new jh(this);
        this.y = viewGroup;
        CharSequence charSequenceZ = z();
        if (!TextUtils.isEmpty(charSequenceZ)) {
            ss ssVar2 = this.q;
            if (ssVar2 != null) {
                ssVar2.o(charSequenceZ);
            } else {
                im imVar = this.o;
                if (imVar != null) {
                    imVar.setWindowTitle(charSequenceZ);
                } else {
                    TextView textView = this.S;
                    if (textView != null) {
                        textView.setText(charSequenceZ);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.y.findViewById(R.id.content);
        View decorView = this.l.getDecorView();
        contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = this.k.obtainStyledAttributes(kt.k);
        if (contentFrameLayout2.b == null) {
            contentFrameLayout2.b = new TypedValue();
        }
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.b);
        if (contentFrameLayout2.c == null) {
            contentFrameLayout2.c = new TypedValue();
        }
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.c);
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            if (contentFrameLayout2.d == null) {
                contentFrameLayout2.d = new TypedValue();
            }
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.d);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            if (contentFrameLayout2.e == null) {
                contentFrameLayout2.e = new TypedValue();
            }
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.e);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            if (contentFrameLayout2.f == null) {
                contentFrameLayout2.f = new TypedValue();
            }
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.f);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            if (contentFrameLayout2.g == null) {
                contentFrameLayout2.g = new TypedValue();
            }
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.g);
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.x = true;
        jx jxVarP = P(0);
        if (this.G || jxVarP.h != null) {
            return;
        }
        W(108);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void G() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        F();
        if (this.z && this.o == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                this.o = new ks((Activity) obj, this.A);
            } else if (obj instanceof Dialog) {
                this.o = new ks((Dialog) obj);
            }
            im imVar = this.o;
            if (imVar != null) {
                imVar.setDefaultDisplayHomeAsUpEnabled(this.af);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oa
    public final void H(oc ocVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ss ssVar = this.q;
        if (ssVar == null || !ssVar.p() || (ViewConfiguration.get(this.k).hasPermanentMenuKey() && !this.q.r())) {
            jx jxVarP = P(0);
            jxVarP.n = true;
            C(jxVarP, false);
            X(jxVarP, null);
            return;
        }
        Window.Callback callbackX = x();
        if (this.q.s()) {
            this.q.q();
            if (this.G) {
                return;
            }
            callbackX.onPanelClosed(108, P(0).h);
            return;
        }
        if (callbackX == null || this.G) {
            return;
        }
        if (this.J && (1 & this.K) != 0) {
            View decorView = this.l.getDecorView();
            Runnable runnable = this.ae;
            decorView.removeCallbacks(runnable);
            runnable.run();
        }
        jx jxVarP2 = P(0);
        oc ocVar2 = jxVarP2.h;
        if (ocVar2 == null || jxVarP2.o || !callbackX.onPreparePanel(0, jxVarP2.g, ocVar2)) {
            return;
        }
        callbackX.onMenuOpened(108, jxVarP2.h);
        this.q.u();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void I() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (this.ah == null || (!P(0).m && this.r == null)) {
                OnBackInvokedCallback onBackInvokedCallback = this.ai;
                if (onBackInvokedCallback != null) {
                    this.ah.unregisterOnBackInvokedCallback(onBackInvokedCallback);
                    this.ai = null;
                    return;
                }
                return;
            }
            if (this.ai == null) {
                OnBackInvokedDispatcher onBackInvokedDispatcher = this.ah;
                OnBackInvokedCallback onBackInvokedCallback2 = new OnBackInvokedCallback() { // from class: jq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final void onBackInvoked() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
                        this.a.K();
                    }
                };
                onBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, onBackInvokedCallback2);
                this.ai = onBackInvokedCallback2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean J(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        View decorView;
        boolean zQ;
        AudioManager audioManager;
        Object obj = this.j;
        if (((obj instanceof ldb) || (obj instanceof kb)) && (decorView = this.l.getDecorView()) != null && ley.w(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            jr jrVar = this.m;
            Window.Callback callback = this.l.getCallback();
            try {
                jrVar.a = true;
                if (callback.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
            } finally {
                jrVar.a = false;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.X = (keyEvent.getFlags() & 128) != 0;
                return false;
            }
            if (keyCode != 82) {
                return false;
            }
            if (keyEvent.getRepeatCount() == 0) {
                jx jxVarP = P(0);
                if (jxVarP.m) {
                    return true;
                }
                M(jxVarP, keyEvent);
            }
            return true;
        }
        if (keyCode == 4) {
            return K();
        }
        if (keyCode != 82) {
            return false;
        }
        if (this.r != null) {
            return true;
        }
        jx jxVarP2 = P(0);
        ss ssVar = this.q;
        if (ssVar == null || !ssVar.p() || ViewConfiguration.get(this.k).hasPermanentMenuKey()) {
            boolean z = jxVarP2.m;
            if (!z && !jxVarP2.l) {
                if (!jxVarP2.k) {
                    return true;
                }
                if (jxVarP2.o) {
                    jxVarP2.k = false;
                    if (!M(jxVarP2, keyEvent)) {
                        return true;
                    }
                }
                X(jxVarP2, keyEvent);
                audioManager = (AudioManager) this.k.getApplicationContext().getSystemService("audio");
                if (audioManager == null) {
                    audioManager.playSoundEffect(0);
                    return true;
                }
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                return true;
            }
            C(jxVarP2, true);
            zQ = z;
        } else if (this.q.s()) {
            zQ = this.q.q();
        } else {
            if (this.G || !M(jxVarP2, keyEvent)) {
                return true;
            }
            zQ = this.q.u();
        }
        if (zQ) {
            audioManager = (AudioManager) this.k.getApplicationContext().getSystemService("audio");
            if (audioManager == null) {
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean K() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z = this.X;
        this.X = false;
        jx jxVarP = P(0);
        if (jxVarP.m) {
            if (!z) {
                C(jxVarP, true);
            }
            return true;
        }
        nb nbVar = this.r;
        if (nbVar != null) {
            nbVar.f();
            return true;
        }
        im imVarB = b();
        return imVarB != null && imVarB.collapseActionView();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oa
    public final boolean L(oc ocVar, MenuItem menuItem) {
        jx jxVarW;
        Window.Callback callbackX = x();
        if (callbackX == null || this.G || (jxVarW = w(ocVar.a())) == null) {
            return false;
        }
        return callbackX.onMenuItemSelected(jxVarW.a, menuItem);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean M(jx jxVar, KeyEvent keyEvent) {
        ss ssVar;
        ss ssVar2;
        Resources.Theme themeNewTheme;
        ss ssVar3;
        ss ssVar4;
        if (this.G) {
            return false;
        }
        if (jxVar.k) {
            return true;
        }
        jx jxVar2 = this.E;
        if (jxVar2 != null && jxVar2 != jxVar) {
            C(jxVar2, false);
        }
        Window.Callback callbackX = x();
        if (callbackX != null) {
            jxVar.g = callbackX.onCreatePanelView(jxVar.a);
        }
        int i2 = jxVar.a;
        boolean z = i2 == 0 || i2 == 108;
        if (z && (ssVar4 = this.q) != null) {
            ssVar4.m();
        }
        if (jxVar.g == null && (!z || !(this.o instanceof kk))) {
            oc ocVar = jxVar.h;
            if (ocVar == null || jxVar.o) {
                if (ocVar == null) {
                    Context context = this.k;
                    if ((i2 == 0 || i2 == 108) && this.q != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.google.android.apps.messaging.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.google.android.apps.messaging.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.google.android.apps.messaging.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            aer aerVar = new aer(context, 0);
                            aerVar.getTheme().setTo(themeNewTheme);
                            context = aerVar;
                        }
                    }
                    oc ocVar2 = new oc(context);
                    ocVar2.b = this;
                    jxVar.a(ocVar2);
                    if (jxVar.h == null) {
                        return false;
                    }
                }
                if (z && (ssVar2 = this.q) != null) {
                    if (this.Q == null) {
                        this.Q = new jm(this);
                    }
                    ssVar2.l(jxVar.h, this.Q);
                }
                jxVar.h.s();
                if (!callbackX.onCreatePanelMenu(i2, jxVar.h)) {
                    jxVar.a(null);
                    if (z && (ssVar = this.q) != null) {
                        ssVar.l(null, this.Q);
                    }
                    return false;
                }
                jxVar.o = false;
            }
            jxVar.h.s();
            Bundle bundle = jxVar.p;
            if (bundle != null) {
                jxVar.h.n(bundle);
                jxVar.p = null;
            }
            if (!callbackX.onPreparePanel(0, jxVar.g, jxVar.h)) {
                if (z && (ssVar3 = this.q) != null) {
                    ssVar3.l(null, this.Q);
                }
                jxVar.h.r();
                return false;
            }
            jxVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            jxVar.h.r();
        }
        jxVar.k = true;
        jxVar.l = false;
        this.E = jxVar;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean N() {
        ViewGroup viewGroup;
        return this.x && (viewGroup = this.y) != null && viewGroup.isLaidOut();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View O(String str, Context context, AttributeSet attributeSet) {
        View viewE;
        View view = null;
        if (this.ag == null) {
            Context context2 = this.k;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(kt.k);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.ag = new AppCompatViewInflater();
            } else {
                try {
                    this.ag = (AppCompatViewInflater) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", a.a(string, "Failed to instantiate custom view inflater ", ". Falling back to default."), th);
                    this.ag = new AppCompatViewInflater();
                }
            }
        }
        AppCompatViewInflater appCompatViewInflater = this.ag;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, kt.B, 0, 0);
        char c = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context aerVar = (resourceId == 0 || ((context instanceof aer) && ((aer) context).a == resourceId)) ? context : new aer(context, resourceId);
        switch (str.hashCode()) {
            case -1946472170:
                if (!str.equals("RatingBar")) {
                    c = 65535;
                    break;
                } else {
                    c = 11;
                    break;
                }
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c = '\b';
                    break;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c = '\n';
                    break;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c = 0;
                    break;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    c = 5;
                    break;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c = '\f';
                    break;
                }
                break;
            case -339785223:
                if (!str.equals("Spinner")) {
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c = 7;
                    break;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c = '\r';
                    break;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c = 1;
                    break;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c = '\t';
                    break;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c = 6;
                    break;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c = 3;
                    break;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                viewE = appCompatViewInflater.e(aerVar, attributeSet);
                break;
            case 1:
                viewE = new AppCompatImageView(aerVar, attributeSet);
                break;
            case 2:
                viewE = appCompatViewInflater.b(aerVar, attributeSet);
                break;
            case 3:
                viewE = new qx(aerVar, attributeSet);
                break;
            case 4:
                viewE = new ru(aerVar, attributeSet);
                break;
            case 5:
                viewE = new AppCompatImageButton(aerVar, attributeSet);
                break;
            case 6:
                viewE = appCompatViewInflater.c(aerVar, attributeSet);
                break;
            case 7:
                viewE = appCompatViewInflater.d(aerVar, attributeSet);
                break;
            case '\b':
                viewE = new qq(aerVar, attributeSet);
                break;
            case '\t':
                viewE = appCompatViewInflater.a(aerVar, attributeSet);
                break;
            case '\n':
                viewE = new rc(aerVar, attributeSet);
                break;
            case 11:
                viewE = new rg(aerVar, attributeSet);
                break;
            case '\f':
                viewE = new rh(aerVar, attributeSet);
                break;
            case '\r':
                viewE = new sk(aerVar, attributeSet);
                break;
            default:
                viewE = null;
                break;
        }
        if (viewE == null && context != aerVar) {
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                Object[] objArr = appCompatViewInflater.f;
                objArr[0] = aerVar;
                objArr[1] = attributeSet;
                if (str.indexOf(46) == -1) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 3) {
                            objArr[0] = null;
                            objArr[1] = null;
                        } else {
                            View viewF = appCompatViewInflater.f(aerVar, str, AppCompatViewInflater.e[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view = viewF;
                            } else {
                                i2++;
                            }
                        }
                    }
                } else {
                    View viewF2 = appCompatViewInflater.f(aerVar, str, null);
                    Object[] objArr2 = appCompatViewInflater.f;
                    objArr2[0] = null;
                    objArr2[1] = null;
                    view = viewF2;
                }
            } catch (Exception unused) {
                Object[] objArr3 = appCompatViewInflater.f;
                objArr3[0] = null;
                objArr3[1] = null;
            } catch (Throwable th2) {
                Object[] objArr4 = appCompatViewInflater.f;
                objArr4[0] = null;
                objArr4[1] = null;
                throw th2;
            }
            viewE = view;
        }
        if (viewE != null) {
            Context context3 = viewE.getContext();
            if ((context3 instanceof ContextWrapper) && viewE.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, AppCompatViewInflater.a);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    viewE.setOnClickListener(new kd(viewE, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = aerVar.obtainStyledAttributes(attributeSet, AppCompatViewInflater.b);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    ley.q(viewE, typedArrayObtainStyledAttributes4.getBoolean(0, false));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = aerVar.obtainStyledAttributes(attributeSet, AppCompatViewInflater.c);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    ley.r(viewE, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = aerVar.obtainStyledAttributes(attributeSet, AppCompatViewInflater.d);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    int[] iArr = ley.a;
                    new lef(Boolean.class).e(viewE, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return viewE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jx P(int i2) {
        jx[] jxVarArr = this.W;
        if (jxVarArr == null || jxVarArr.length <= i2) {
            jx[] jxVarArr2 = new jx[i2 + 1];
            if (jxVarArr != null) {
                System.arraycopy(jxVarArr, 0, jxVarArr2, 0, jxVarArr.length);
            }
            this.W = jxVarArr2;
            jxVarArr = jxVarArr2;
        }
        jx jxVar = jxVarArr[i2];
        if (jxVar != null) {
            return jxVar;
        }
        jx jxVar2 = new jx(i2);
        jxVarArr[i2] = jxVar2;
        return jxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean Q(jx jxVar, int i2, KeyEvent keyEvent) {
        oc ocVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((jxVar.k || M(jxVar, keyEvent)) && (ocVar = jxVar.h) != null) {
            return ocVar.performShortcut(i2, keyEvent, 1);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v18, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(boolean z, boolean z2) throws PackageManager.NameNotFoundException {
        int i2;
        ju juVar;
        if (this.G) {
            return;
        }
        int iS = s();
        Context context = this.k;
        int iT = t(context, iS);
        lah lahVarY = Build.VERSION.SDK_INT < 33 ? y(context) : null;
        if (!z2 && lahVarY != null) {
            lahVarY = jp.a(context.getResources().getConfiguration());
        }
        lah lahVar = lahVarY;
        Configuration configurationV = v(context, iT, lahVar, null, false);
        boolean z3 = false;
        if (!this.ab) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    i2 = 0;
                } else {
                    try {
                        ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                        if (activityInfo != null) {
                            this.aa = activityInfo.configChanges;
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                        this.aa = 0;
                    }
                    this.ab = true;
                    i2 = this.aa;
                }
            } else {
                this.ab = true;
                i2 = this.aa;
            }
        }
        Configuration configuration = this.H;
        if (configuration == null) {
            configuration = this.k.getResources().getConfiguration();
        }
        int i3 = configuration.uiMode & 48;
        int i4 = configurationV.uiMode & 48;
        lah lahVarA = jp.a(configuration);
        lah lahVarA2 = lahVar == null ? null : jp.a(configurationV);
        int i5 = i3 != i4 ? 512 : 0;
        if (lahVarA2 != null && !lahVarA.equals(lahVarA2)) {
            i5 |= 8196;
        }
        if (((~i2) & i5) != 0 && z && this.F && (i || this.Y)) {
            Object obj2 = this.j;
            if (obj2 instanceof Activity) {
                Activity activity = (Activity) obj2;
                if (!activity.isChild()) {
                    if (Build.VERSION.SDK_INT >= 31 && (i5 & 8192) != 0) {
                        activity.getWindow().getDecorView().setLayoutDirection(configurationV.getLayoutDirection());
                    }
                    kul.a(activity);
                    z3 = true;
                }
            }
        }
        if (z3 || i5 == 0) {
            if (z3) {
            }
            if (lahVarA2 != null) {
                LocaleList.setDefault(LocaleList.forLanguageTags(jp.a(this.k.getResources().getConfiguration()).e()));
            }
            if (iS != 0) {
                T(this.k).d();
            } else {
                ju juVar2 = this.ac;
                if (juVar2 != null) {
                    juVar2.c();
                }
                if (iS == 3) {
                    S(this.k).d();
                    return;
                }
            }
            juVar = this.ad;
            if (juVar == null) {
                juVar.c();
                return;
            }
            return;
        }
        int i6 = i5 & i2;
        Context context2 = this.k;
        Resources resources = context2.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i4;
        if (lahVarA2 != null) {
            jp.b(configuration2, lahVarA2);
        }
        resources.updateConfiguration(configuration2, null);
        int i7 = this.I;
        if (i7 != 0) {
            context2.setTheme(i7);
            context2.getTheme().applyStyle(this.I, true);
        }
        if (i6 == i5) {
            Object obj3 = this.j;
            if (obj3 instanceof Activity) {
                Activity activity2 = (Activity) obj3;
                if (activity2 instanceof lvj) {
                    if (((lvj) activity2).P().a().a(lvb.c)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.Y && !this.G) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        Object obj4 = this.j;
        if (obj4 instanceof iy) {
            if ((i5 & 512) != 0) {
                ((iy) obj4).s();
            }
            if ((i5 & 4) != 0) {
                ((iy) obj4).r();
            }
        }
        if (lahVarA2 != null) {
        }
        if (iS != 0) {
        }
        juVar = this.ad;
        if (juVar == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final Context a() {
        return this.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final im b() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        G();
        return this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final View c(int i2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        F();
        return this.l.findViewById(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void d(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        F();
        ((ViewGroup) this.y.findViewById(R.id.content)).addView(view, layoutParams);
        this.m.a(this.l.getCallback());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void e() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof jz) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void f() {
        if (this.o == null || b().invalidateOptionsMenu()) {
            return;
        }
        W(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    @Override // defpackage.je
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        if (this.j instanceof Activity) {
            synchronized (je.g) {
                je.i(this);
            }
        }
        if (this.J) {
            this.l.getDecorView().removeCallbacks(this.ae);
        }
        this.G = true;
        if (this.Z != -100) {
            Object obj = this.j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                N.put(obj.getClass().getName(), Integer.valueOf(this.Z));
            } else {
                N.remove(this.j.getClass().getName());
            }
        }
        im imVar = this.o;
        if (imVar != null) {
            imVar.onDestroy();
        }
        ju juVar = this.ac;
        if (juVar != null) {
            juVar.c();
        }
        ju juVar2 = this.ad;
        if (juVar2 != null) {
            juVar2.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void h() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        im imVarB = b();
        if (imVarB != null) {
            imVarB.setShowHideAnimationEnabled(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void j(int i2) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        F();
        ViewGroup viewGroup = (ViewGroup) this.y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.k).inflate(i2, viewGroup);
        this.m.a(this.l.getCallback());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void k(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        F();
        ViewGroup viewGroup = (ViewGroup) this.y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.m.a(this.l.getCallback());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void l(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        F();
        ViewGroup viewGroup = (ViewGroup) this.y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.m.a(this.l.getCallback());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void m(int i2) throws PackageManager.NameNotFoundException {
        if (this.Z != i2) {
            this.Z = i2;
            if (this.F) {
                p();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void n(CharSequence charSequence) {
        this.P = charSequence;
        ss ssVar = this.q;
        if (ssVar != null) {
            ssVar.o(charSequence);
            return;
        }
        im imVar = this.o;
        if (imVar != null) {
            imVar.setWindowTitle(charSequence);
            return;
        }
        TextView textView = this.S;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return O(str, context, attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void p() throws PackageManager.NameNotFoundException {
        Z(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void q() throws PackageManager.NameNotFoundException {
        String strC;
        this.F = true;
        Z(false);
        V();
        Object obj = this.j;
        if (obj instanceof Activity) {
            try {
                strC = kuw.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                im imVar = this.o;
                if (imVar == null) {
                    this.af = true;
                } else {
                    imVar.setDefaultDisplayHomeAsUpEnabled(true);
                }
            }
            synchronized (je.g) {
                je.i(this);
                je.f.add(new WeakReference(this));
            }
        }
        this.H = new Configuration(this.k.getResources().getConfiguration());
        this.Y = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.je
    public final void r(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = 109;
        }
        if (this.D && i2 == 108) {
            return;
        }
        if (this.z && i2 == 1) {
            this.z = false;
        }
        if (i2 == 1) {
            Y();
            this.D = true;
            return;
        }
        if (i2 == 2) {
            Y();
            this.T = true;
            return;
        }
        if (i2 == 5) {
            Y();
            this.U = true;
            return;
        }
        if (i2 == 10) {
            Y();
            this.B = true;
        } else if (i2 == 108) {
            Y();
            this.z = true;
        } else if (i2 != 109) {
            this.l.requestFeature(i2);
        } else {
            Y();
            this.A = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int s() {
        int i2 = this.Z;
        return i2 != -100 ? i2 : je.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int t(Context context, int i2) {
        long j;
        int i3;
        if (i2 == -100) {
            return -1;
        }
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        return ((js) S(context)).a.isPowerSaveMode() ? 2 : 1;
                    }
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
            } else {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                kn knVar = ((jv) T(context)).a;
                km kmVar = knVar.c;
                if (kmVar.b > System.currentTimeMillis()) {
                    i3 = kmVar.a;
                } else {
                    Context context2 = knVar.b;
                    Location locationA = kya.b(context2, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? knVar.a("network") : null;
                    Location locationA2 = kya.b(context2, "android.permission.ACCESS_FINE_LOCATION") == 0 ? knVar.a("gps") : null;
                    if (locationA2 == null || locationA == null ? locationA2 != null : locationA2.getTime() > locationA.getTime()) {
                        locationA = locationA2;
                    }
                    if (locationA == null) {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i4 = Calendar.getInstance().get(11);
                        return (i4 < 6 || i4 >= 22) ? 2 : 1;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (kl.a == null) {
                        kl.a = new kl();
                    }
                    kl klVar = kl.a;
                    klVar.a(jCurrentTimeMillis - 86400000, locationA.getLatitude(), locationA.getLongitude());
                    klVar.a(jCurrentTimeMillis, locationA.getLatitude(), locationA.getLongitude());
                    int i5 = klVar.d;
                    long j2 = klVar.c;
                    long j3 = klVar.b;
                    klVar.a(jCurrentTimeMillis + 86400000, locationA.getLatitude(), locationA.getLongitude());
                    long j4 = klVar.c;
                    if (j2 == -1 || j3 == -1) {
                        j = jCurrentTimeMillis + 43200000;
                    } else {
                        if (jCurrentTimeMillis > j3) {
                            j2 = j4;
                        } else if (jCurrentTimeMillis > j2) {
                            j2 = j3;
                        }
                        j = j2 + 60000;
                    }
                    kmVar.a = 1 == i5;
                    kmVar.b = j;
                    i3 = i5;
                }
                if (i3 == 0) {
                    return 1;
                }
            }
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Context u() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        im imVarB = b();
        Context themedContext = imVarB != null ? imVarB.getThemedContext() : null;
        return themedContext == null ? this.k : themedContext;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Configuration v(Context context, int i2, lah lahVar, Configuration configuration, boolean z) {
        int i3 = i2 != 1 ? i2 != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (lahVar != null) {
            jp.b(configuration2, lahVar);
        }
        return configuration2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final jx w(Menu menu) {
        jx[] jxVarArr = this.W;
        int length = jxVarArr != null ? jxVarArr.length : 0;
        for (int i2 = 0; i2 < length; i2++) {
            jx jxVar = jxVarArr[i2];
            if (jxVar != null && jxVar.h == menu) {
                return jxVar;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final Window.Callback x() {
        return this.l.getCallback();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final lah y(Context context) {
        lah lahVar;
        lah lahVarB;
        if (Build.VERSION.SDK_INT >= 33 || (lahVar = je.c) == null) {
            return null;
        }
        lah lahVarA = jp.a(context.getApplicationContext().getResources().getConfiguration());
        if (lahVar.g()) {
            lahVarB = lah.a;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i2 = 0;
            while (i2 < lahVar.a() + lahVarA.a()) {
                Locale localeF = i2 < lahVar.a() ? lahVar.f(i2) : lahVarA.f(i2 - lahVar.a());
                if (localeF != null) {
                    linkedHashSet.add(localeF);
                }
                i2++;
            }
            lahVarB = lah.b((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
        }
        return lahVarB.g() ? lahVarA : lahVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final CharSequence z() {
        Object obj = this.j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.P;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return O(str, context, attributeSet);
    }
}
