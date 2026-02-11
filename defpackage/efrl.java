package defpackage;

import android.R;
import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.LinearLayout;
import com.android.vcard.VCardConfig;
import com.google.android.setupcompat.internal.TemplateLayout;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.MetricKey;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class efrl extends TemplateLayout {
    public static final efte a = new efte("PartnerCustomizationLayout");
    public Activity b;
    fi c;
    final ViewTreeObserver.OnWindowFocusChangeListener d;
    private boolean g;
    private boolean h;
    private boolean i;
    private int j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efrl(Context context) {
        this(context, 0, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void l(AttributeSet attributeSet, int i) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, efrm.d, i, 0);
        boolean z = true;
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(1, true);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(attributeSet, efrm.a, i, 0);
        this.j = typedArrayObtainStyledAttributes2.getDimensionPixelSize(13, typedArrayObtainStyledAttributes2.getDimensionPixelSize(17, 0));
        typedArrayObtainStyledAttributes2.recycle();
        if (z2) {
            setSystemUiVisibility(1024);
        }
        k(efsz.class, new efsz(this, this.b.getWindow(), attributeSet, i));
        k(efta.class, new efta(this, this.b.getWindow()));
        k(efss.class, new efss(this, attributeSet, i));
        efta eftaVar = (efta) i(efta.class);
        if (Build.VERSION.SDK_INT >= 27) {
            TemplateLayout templateLayout = eftaVar.a;
            TypedArray typedArrayObtainStyledAttributes3 = templateLayout.getContext().obtainStyledAttributes(attributeSet, efrm.f, i, 0);
            int color = typedArrayObtainStyledAttributes3.getColor(1, 0);
            eftaVar.e = color;
            eftaVar.a(color);
            Window window = eftaVar.b;
            if (window != null && (window.getDecorView().getSystemUiVisibility() & 16) != 16) {
                z = false;
            }
            boolean zL = typedArrayObtainStyledAttributes3.getBoolean(0, z);
            if (window != null) {
                if (eftaVar.c) {
                    Context context = templateLayout.getContext();
                    zL = efsj.h(context).l(context, efsh.CONFIG_LIGHT_NAVIGATION_BAR, false);
                }
                if (zL) {
                    window.getDecorView().setSystemUiVisibility(16 | window.getDecorView().getSystemUiVisibility());
                } else {
                    window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() & (-17));
                }
            }
            if (Build.VERSION.SDK_INT >= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = templateLayout.getContext().obtainStyledAttributes(new int[]{R.attr.navigationBarDividerColor});
                int color2 = typedArrayObtainStyledAttributes3.getColor(2, typedArrayObtainStyledAttributes4.getColor(0, 0));
                if (Build.VERSION.SDK_INT >= 28 && window != null) {
                    if (eftaVar.c) {
                        Context context2 = templateLayout.getContext();
                        efsj efsjVarH = efsj.h(context2);
                        efsh efshVar = efsh.CONFIG_NAVIGATION_BAR_DIVIDER_COLOR;
                        if (efsjVarH.t(efshVar)) {
                            color2 = efsj.h(context2).c(context2, efshVar);
                        }
                    }
                    window.setNavigationBarDividerColor(color2);
                }
                typedArrayObtainStyledAttributes4.recycle();
            }
            typedArrayObtainStyledAttributes3.recycle();
        }
        this.b.getWindow().addFlags(Integer.MIN_VALUE);
        this.b.getWindow().clearFlags(VCardConfig.FLAG_APPEND_TYPE_PARAM);
        this.b.getWindow().clearFlags(VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.setupcompat.internal.TemplateLayout
    protected View a(LayoutInflater layoutInflater, int i) {
        if (i == 0) {
            i = com.google.android.apps.messaging.R.layout.partner_customization_layout;
        }
        return h(layoutInflater, 0, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.setupcompat.internal.TemplateLayout
    protected ViewGroup b(int i) {
        if (i == 0) {
            i = com.google.android.apps.messaging.R.id.suc_layout_content;
        }
        return super.b(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.setupcompat.internal.TemplateLayout
    protected final void c(AttributeSet attributeSet, int i) {
        boolean z = true;
        this.g = true;
        this.b = efsj.e(getContext());
        efte efteVar = a;
        efteVar.a(a.r(efsj.o(getContext()), "Flag of isEnhancedSetupDesignMetricsEnabled="));
        if (efsj.o(getContext())) {
            Activity activity = this.b;
            if (activity instanceof eg) {
                this.c = new efrk(this);
                fr frVarA = ((eg) activity).a();
                fi fiVar = this.c;
                er erVar = frVarA.l;
                fiVar.getClass();
                erVar.a.add(new eq(fiVar));
                efteVar.a("Register the onFragmentAttached lifecycle callbacks to ".concat(String.valueOf(activity.getClass().getSimpleName())));
            }
        }
        boolean zA = eftj.a(this.b.getIntent());
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, efrm.d, i, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            efteVar.d("Attribute sucUsePartnerResource not found in ".concat(String.valueOf(String.valueOf(this.b.getComponentName()))));
        }
        if (!zA && !typedArrayObtainStyledAttributes.getBoolean(2, true)) {
            z = false;
        }
        this.g = z;
        this.i = typedArrayObtainStyledAttributes.hasValue(0);
        this.h = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        efteVar.a("activity=" + this.b.getClass().getSimpleName() + " isSetupFlow=" + zA + " enablePartnerResourceLoading=true usePartnerResourceAttr=" + this.g + " useDynamicColor=" + this.i + " useFullDynamicColorAttr=" + this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        Bundle bundle;
        if (!eftb.a() || !efsj.h(getContext()).m()) {
            return false;
        }
        if (this.i) {
            return true;
        }
        Context context = getContext();
        if (efsj.e == null) {
            try {
                efsj.e = context.getContentResolver().call(efsj.g(), "isDynamicColorEnabled", (String) null, (Bundle) null);
                bundle = efsj.e;
                if (bundle == null && bundle.getBoolean("isDynamicColorEnabled", false)) {
                    return true;
                }
            } catch (IllegalArgumentException | SecurityException unused) {
                Log.w(efsj.a, "SetupWizard dynamic color supporting status unknown; return as false.");
                efsj.e = null;
            }
        } else {
            bundle = efsj.e;
            if (bundle == null) {
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        return this.g && Build.VERSION.SDK_INT >= 29 && efsj.h(getContext()).m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        if (d()) {
            return this.h || efsj.v(getContext());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        LinearLayout linearLayout;
        if (efsj.r(getContext()) && windowInsets.getSystemWindowInsetBottom() > 0) {
            a.a("NavigationBarHeight: " + windowInsets.getSystemWindowInsetBottom());
            efss efssVar = (efss) i(efss.class);
            LinearLayout linearLayout2 = efssVar.g;
            View viewFindViewById = findViewById(com.google.android.apps.messaging.R.id.suc_layout_status);
            efsj efsjVarH = efsj.h(getContext());
            efsh efshVar = efsh.CONFIG_FOOTER_BUTTON_PADDING_BOTTOM;
            if (efsjVarH.t(efshVar)) {
                this.j = (int) efsj.h(getContext()).a(getContext(), efshVar);
            }
            if (efssVar == null || (linearLayout = efssVar.g) == null || linearLayout.getVisibility() == 8) {
                viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), this.j + windowInsets.getSystemWindowInsetBottom());
            } else {
                linearLayout2.setPadding(linearLayout2.getPaddingLeft(), linearLayout2.getPaddingTop(), linearLayout2.getPaddingRight(), this.j + windowInsets.getSystemWindowInsetBottom());
                viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), 0);
            }
        }
        return super.onApplyWindowInsets(windowInsets);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        FragmentManager fragmentManager;
        super.onAttachedToWindow();
        Activity activity = this.b;
        efrj efrjVar = new efrj(this);
        String str = efrr.a;
        efrr efrrVar = null;
        if (!eftj.a(activity.getIntent()) || (fragmentManager = activity.getFragmentManager()) == null || fragmentManager.isDestroyed()) {
            efrr.b.a("Skip attach " + activity.getClass().getSimpleName() + " because it's not in SUW flow.");
        } else {
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("lifecycle_monitor");
            if (fragmentFindFragmentByTag == null) {
                efrr efrrVar2 = new efrr();
                efrrVar2.c = efrjVar;
                try {
                    fragmentManager.beginTransaction().add(efrrVar2, "lifecycle_monitor").commitNow();
                    fragmentFindFragmentByTag = efrrVar2;
                } catch (IllegalStateException e) {
                    efrr.b.e("Error occurred when attach to Activity:".concat(String.valueOf(String.valueOf(activity.getComponentName()))), e);
                }
            } else if (fragmentFindFragmentByTag instanceof efrr) {
                efrr.b.a("Find an existing fragment that belongs to ".concat(String.valueOf(activity.getClass().getSimpleName())));
            } else {
                Log.wtf(efrr.a, String.valueOf(activity.getClass().getSimpleName()).concat(" Incorrect instance on lifecycle fragment."));
            }
            efrrVar = (efrr) fragmentFindFragmentByTag;
        }
        if (efrrVar == null) {
            efte efteVar = a;
            Activity activity2 = this.b;
            efteVar.a("Unable to attach lifecycle fragment to the host activity. Activity=".concat(String.valueOf(activity2 != null ? activity2.getClass().getSimpleName() : "null")));
        }
        if (eftj.a(this.b.getIntent())) {
            getViewTreeObserver().addOnWindowFocusChangeListener(this.d);
        }
        efss efssVar = (efss) i(efss.class);
        efsg efsgVar = efssVar.r;
        efsgVar.b(efssVar.i(), false);
        efsgVar.c(efssVar.j(), false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d5, code lost:
    
        r0.remove(r2);
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        if (Build.VERSION.SDK_INT >= 29 && eftj.a(this.b.getIntent())) {
            efss efssVar = (efss) i(efss.class);
            if (efssVar != null) {
                efssVar.e();
                efst efstVar = efssVar.h;
                efst efstVar2 = efssVar.i;
                PersistableBundle persistableBundleA = efstVar != null ? efstVar.a("PrimaryFooterButton") : PersistableBundle.EMPTY;
                PersistableBundle persistableBundleA2 = efstVar2 != null ? efstVar2.a("SecondaryFooterButton") : PersistableBundle.EMPTY;
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putLong("onDetachedFromWindow", System.nanoTime());
                efsf.a(getContext(), CustomEvent.b(MetricKey.b("SetupCompatMetrics", this.b), efrs.b(efssVar.a(), persistableBundleA, persistableBundleA2, PersistableBundle.EMPTY, persistableBundle)));
            } else {
                a.f("FooterBarMixin is null");
                PersistableBundle persistableBundle2 = new PersistableBundle();
                persistableBundle2.putLong("onDetachedFromWindow", System.nanoTime());
                efsf.a(getContext(), CustomEvent.b(MetricKey.b("SetupCompatMetrics", this.b), persistableBundle2));
            }
        }
        getViewTreeObserver().removeOnWindowFocusChangeListener(this.d);
        if (efsj.o(getContext())) {
            Activity activity = this.b;
            if (activity instanceof eg) {
                fr frVarA = ((eg) activity).a();
                fi fiVar = this.c;
                er erVar = frVarA.l;
                fiVar.getClass();
                CopyOnWriteArrayList copyOnWriteArrayList = erVar.a;
                synchronized (copyOnWriteArrayList) {
                    int size = copyOnWriteArrayList.size();
                    while (true) {
                        if (i >= size) {
                            break;
                        } else if (((eq) copyOnWriteArrayList.get(i)).a == fiVar) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public efrl(Context context, int i) {
        this(context, i, 0);
    }

    public efrl(Context context, int i, int i2) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        super(context, i, i2);
        this.d = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: efri
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                efrl efrlVar = this.a;
                efrw efrwVarA = efrw.a(efrlVar.getContext());
                String shortString = efrlVar.b.getComponentName().toShortString();
                Activity activity = efrlVar.b;
                Bundle bundle = new Bundle();
                bundle.putString("packageName", activity.getComponentName().getPackageName());
                bundle.putString("screenName", activity.getComponentName().getShortClassName());
                bundle.putInt("hash", efrlVar.hashCode());
                bundle.putBoolean("focus", z);
                bundle.putLong("timeInMillis", System.currentTimeMillis());
                efrwVarA.e(shortString, bundle);
            }
        };
        l(null, com.google.android.apps.messaging.R.attr.sucLayoutTheme);
    }

    public efrl(Context context, AttributeSet attributeSet) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        super(context, attributeSet);
        this.d = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: efri
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                efrl efrlVar = this.a;
                efrw efrwVarA = efrw.a(efrlVar.getContext());
                String shortString = efrlVar.b.getComponentName().toShortString();
                Activity activity = efrlVar.b;
                Bundle bundle = new Bundle();
                bundle.putString("packageName", activity.getComponentName().getPackageName());
                bundle.putString("screenName", activity.getComponentName().getShortClassName());
                bundle.putInt("hash", efrlVar.hashCode());
                bundle.putBoolean("focus", z);
                bundle.putLong("timeInMillis", System.currentTimeMillis());
                efrwVarA.e(shortString, bundle);
            }
        };
        l(attributeSet, com.google.android.apps.messaging.R.attr.sucLayoutTheme);
    }

    public efrl(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        super(context, attributeSet, i);
        this.d = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: efri
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                efrl efrlVar = this.a;
                efrw efrwVarA = efrw.a(efrlVar.getContext());
                String shortString = efrlVar.b.getComponentName().toShortString();
                Activity activity = efrlVar.b;
                Bundle bundle = new Bundle();
                bundle.putString("packageName", activity.getComponentName().getPackageName());
                bundle.putString("screenName", activity.getComponentName().getShortClassName());
                bundle.putInt("hash", efrlVar.hashCode());
                bundle.putBoolean("focus", z);
                bundle.putLong("timeInMillis", System.currentTimeMillis());
                efrwVarA.e(shortString, bundle);
            }
        };
        l(attributeSet, i);
    }
}
