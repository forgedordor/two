package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.support.v7.widget.Toolbar;
import android.util.Log;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.apps.messaging.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes.dex */
public class iy extends eg implements iz, kxf {
    private je su;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public iy() {
        U().b("androidx:appcompat", new iw(this));
        x(new ix(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void fd() {
        lxr.b(getWindow().getDecorView(), this);
        lxs.b(getWindow().getDecorView(), this);
        pje.b(getWindow().getDecorView(), this);
        acl.a(getWindow().getDecorView(), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        fd();
        l().d(view, layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:198:0x008a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x00bc */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v8, types: [org.xmlpull.v1.XmlSerializer] */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void attachBaseContext(final Context context) {
        Context context2;
        Configuration configuration;
        Context context3;
        Method method;
        jz jzVar = (jz) l();
        jzVar.F = true;
        int iT = jzVar.t(context, jzVar.s());
        if (jz.o(context) && je.o(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (je.h) {
                    lah lahVar = je.c;
                    if (lahVar == null) {
                        if (je.d == null) {
                            je.d = lah.c(cf.a(context));
                        }
                        if (!je.d.g()) {
                            je.c = je.d;
                        }
                    } else if (!lahVar.equals(je.d)) {
                        lah lahVar2 = je.c;
                        je.d = lahVar2;
                        String strE = lahVar2.e();
                        synchronized (cf.a) {
                            ?? Equals = strE.equals("");
                            if (Equals != 0) {
                                context.deleteFile("android.support.v7.app.AppCompatDelegate.application_locales_record_file");
                            } else {
                                try {
                                    Equals = context.openFileOutput("android.support.v7.app.AppCompatDelegate.application_locales_record_file", 0);
                                    ?? NewSerializer = Xml.newSerializer();
                                    try {
                                        try {
                                            NewSerializer.setOutput(Equals, null);
                                            NewSerializer.startDocument("UTF-8", true);
                                            NewSerializer.startTag(null, "locales");
                                            NewSerializer.attribute(null, "application_locales", strE);
                                            NewSerializer.endTag(null, "locales");
                                            NewSerializer.endDocument();
                                        } catch (Exception e) {
                                            Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", e);
                                            if (Equals != 0) {
                                            }
                                        }
                                        if (Equals != 0) {
                                            try {
                                                Equals.close();
                                            } catch (IOException unused) {
                                            }
                                        }
                                    } catch (Throwable th) {
                                        if (Equals == 0) {
                                            throw th;
                                        }
                                        try {
                                            Equals.close();
                                            throw th;
                                        } catch (IOException unused2) {
                                            throw th;
                                        }
                                    }
                                } catch (FileNotFoundException unused3) {
                                    Equals = String.format("Storing App Locales : FileNotFoundException: Cannot open file %s for writing ", "android.support.v7.app.AppCompatDelegate.application_locales_record_file");
                                    Log.w("AppLocalesStorageHelper", (String) Equals);
                                }
                            }
                        }
                    }
                }
            } else if (!je.e) {
                je.a.execute(new Runnable() { // from class: ja
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
                    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final void run() {
                        lah lahVarD;
                        Object systemService;
                        Context contextA;
                        int i = je.b;
                        if (Build.VERSION.SDK_INT >= 33) {
                            Context context4 = context;
                            ComponentName componentName = new ComponentName(context4, "android.support.v7.app.AppLocalesMetadataHolderService");
                            if (context4.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    csr csrVar = new csr(je.f);
                                    while (true) {
                                        if (!csrVar.hasNext()) {
                                            systemService = null;
                                            break;
                                        }
                                        je jeVar = (je) ((WeakReference) csrVar.next()).get();
                                        if (jeVar != null && (contextA = jeVar.a()) != null) {
                                            systemService = contextA.getSystemService("locale");
                                            break;
                                        }
                                    }
                                    lahVarD = systemService != null ? lah.d(ja$$ExternalSyntheticApiModelOutline0.m(systemService).getApplicationLocales()) : lah.a;
                                    if (lahVarD.g()) {
                                        String strA = cf.a(context4);
                                        Object systemService2 = context4.getSystemService("locale");
                                        if (systemService2 != null) {
                                            ja$$ExternalSyntheticApiModelOutline0.m(systemService2).setApplicationLocales(LocaleList.forLanguageTags(strA));
                                        }
                                    }
                                    context4.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                                } else {
                                    lahVarD = je.c;
                                    if (lahVarD == null) {
                                    }
                                    if (lahVarD.g()) {
                                    }
                                    context4.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                                }
                            }
                        }
                        je.e = true;
                    }
                });
            }
        }
        lah lahVarY = jzVar.y(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(jzVar.v(context2, iT, lahVarY, null, false));
            } catch (IllegalStateException unused4) {
            }
            context3 = context2;
            super.attachBaseContext(context3);
        }
        context2 = context;
        if (context2 instanceof aer) {
            try {
                ((aer) context2).a(jzVar.v(context2, iT, lahVarY, null, false));
            } catch (IllegalStateException unused5) {
            }
            context3 = context2;
        } else if (jz.i) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context2.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context2.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                Configuration configuration5 = new Configuration();
                configuration5.fontScale = 0.0f;
                if (configuration4 != null && configuration3.diff(configuration4) != 0) {
                    if (configuration3.fontScale != configuration4.fontScale) {
                        configuration5.fontScale = configuration4.fontScale;
                    }
                    if (configuration3.mcc != configuration4.mcc) {
                        configuration5.mcc = configuration4.mcc;
                    }
                    if (configuration3.mnc != configuration4.mnc) {
                        configuration5.mnc = configuration4.mnc;
                    }
                    LocaleList locales = configuration3.getLocales();
                    LocaleList locales2 = configuration4.getLocales();
                    if (!locales.equals(locales2)) {
                        configuration5.setLocales(locales2);
                        configuration5.locale = configuration4.locale;
                    }
                    if (configuration3.touchscreen != configuration4.touchscreen) {
                        configuration5.touchscreen = configuration4.touchscreen;
                    }
                    if (configuration3.keyboard != configuration4.keyboard) {
                        configuration5.keyboard = configuration4.keyboard;
                    }
                    if (configuration3.keyboardHidden != configuration4.keyboardHidden) {
                        configuration5.keyboardHidden = configuration4.keyboardHidden;
                    }
                    if (configuration3.navigation != configuration4.navigation) {
                        configuration5.navigation = configuration4.navigation;
                    }
                    if (configuration3.navigationHidden != configuration4.navigationHidden) {
                        configuration5.navigationHidden = configuration4.navigationHidden;
                    }
                    if (configuration3.orientation != configuration4.orientation) {
                        configuration5.orientation = configuration4.orientation;
                    }
                    if ((configuration3.screenLayout & 15) != (configuration4.screenLayout & 15)) {
                        configuration5.screenLayout |= configuration4.screenLayout & 15;
                    }
                    if ((configuration3.screenLayout & 192) != (configuration4.screenLayout & 192)) {
                        configuration5.screenLayout |= configuration4.screenLayout & 192;
                    }
                    if ((configuration3.screenLayout & 48) != (configuration4.screenLayout & 48)) {
                        configuration5.screenLayout |= configuration4.screenLayout & 48;
                    }
                    if ((configuration3.screenLayout & 768) != (configuration4.screenLayout & 768)) {
                        configuration5.screenLayout |= configuration4.screenLayout & 768;
                    }
                    if ((configuration3.colorMode & 3) != (configuration4.colorMode & 3)) {
                        configuration5.colorMode |= configuration4.colorMode & 3;
                    }
                    if ((configuration3.colorMode & 12) != (configuration4.colorMode & 12)) {
                        configuration5.colorMode |= configuration4.colorMode & 12;
                    }
                    if ((configuration3.uiMode & 15) != (configuration4.uiMode & 15)) {
                        configuration5.uiMode |= configuration4.uiMode & 15;
                    }
                    if ((configuration3.uiMode & 48) != (configuration4.uiMode & 48)) {
                        configuration5.uiMode |= configuration4.uiMode & 48;
                    }
                    if (configuration3.screenWidthDp != configuration4.screenWidthDp) {
                        configuration5.screenWidthDp = configuration4.screenWidthDp;
                    }
                    if (configuration3.screenHeightDp != configuration4.screenHeightDp) {
                        configuration5.screenHeightDp = configuration4.screenHeightDp;
                    }
                    if (configuration3.smallestScreenWidthDp != configuration4.smallestScreenWidthDp) {
                        configuration5.smallestScreenWidthDp = configuration4.smallestScreenWidthDp;
                    }
                    if (configuration3.densityDpi != configuration4.densityDpi) {
                        configuration5.densityDpi = configuration4.densityDpi;
                    }
                }
                configuration = configuration5;
            }
            Configuration configurationV = jzVar.v(context2, iT, lahVarY, configuration, true);
            aer aerVar = new aer(context2, R.style.Theme_AppCompat_Empty);
            aerVar.a(configurationV);
            try {
                if (context2.getTheme() != null) {
                    Resources.Theme theme = aerVar.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        theme.rebase();
                    } else {
                        synchronized (kyx.a) {
                            if (kyx.c) {
                                method = kyx.b;
                                if (method != null) {
                                }
                            } else {
                                try {
                                    kyx.b = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    kyx.b.setAccessible(true);
                                } catch (NoSuchMethodException e2) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e2);
                                }
                                kyx.c = true;
                                method = kyx.b;
                                if (method != null) {
                                    try {
                                        method.invoke(theme, null);
                                    } catch (IllegalAccessException | InvocationTargetException e3) {
                                        Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                                        kyx.b = null;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused6) {
            }
            context3 = aerVar;
        } else {
            context3 = context2;
        }
        super.attachBaseContext(context3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        im imVarK = k();
        if (getWindow().hasFeature(0)) {
            if (imVarK == null || !imVarK.closeOptionsMenu()) {
                super.closeOptionsMenu();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hl, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        im imVarK = k();
        if (keyCode == 82 && imVarK != null && imVarK.onMenuKeyEvent(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final View findViewById(int i) {
        return l().c(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        jz jzVar = (jz) l();
        if (jzVar.p == null) {
            jzVar.G();
            im imVar = jzVar.o;
            jzVar.p = new ni(imVar != null ? imVar.getThemedContext() : jzVar.k);
        }
        return jzVar.p;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean hb() {
        Intent intentA = kuw.a(this);
        if (intentA == null) {
            return false;
        }
        if (!shouldUpRecreateTask(intentA)) {
            navigateUpTo(intentA);
            return true;
        }
        kxg kxgVar = new kxg(this);
        Intent intentJ = j();
        if (intentJ == null) {
            intentJ = kuw.a(this);
        }
        if (intentJ != null) {
            ComponentName component = intentJ.getComponent();
            if (component == null) {
                component = intentJ.resolveActivity(kxgVar.a.getPackageManager());
            }
            kxgVar.f(component);
            kxgVar.d(intentJ);
        }
        kxgVar.b();
        try {
            finishAffinity();
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jl hc() {
        return new jl((jz) l());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        l().f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kxf
    public final Intent j() {
        return kuw.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public im k() {
        return l().b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final je l() {
        if (this.su == null) {
            int i = je.b;
            this.su = new jz(this, null, this, this);
        }
        return this.su;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void n(Toolbar toolbar) {
        jz jzVar = (jz) l();
        if (jzVar.j instanceof Activity) {
            im imVarB = jzVar.b();
            if (imVarB instanceof ks) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            jzVar.p = null;
            if (imVarB != null) {
                imVarB.onDestroy();
            }
            jzVar.o = null;
            if (toolbar != null) {
                kk kkVar = new kk(toolbar, jzVar.z(), jzVar.m);
                jzVar.o = kkVar;
                jzVar.m.d = kkVar.d;
                if (!toolbar.C) {
                    toolbar.C = true;
                    toolbar.z();
                }
            } else {
                jzVar.m.d = null;
            }
            jzVar.f();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o() {
        l().f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        im imVarB;
        super.onConfigurationChanged(configuration);
        jz jzVar = (jz) l();
        if (jzVar.z && jzVar.x && (imVarB = jzVar.b()) != null) {
            imVarB.onConfigurationChanged(configuration);
        }
        Context context = jzVar.k;
        qu.d().e(context);
        jzVar.H = new Configuration(context.getResources().getConfiguration());
        jzVar.R(false, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eg, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        l().g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eg, defpackage.abi, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        im imVarK = k();
        if (menuItem.getItemId() != 16908332 || imVarK == null || (imVarK.getDisplayOptions() & 4) == 0) {
            return false;
        }
        return hb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((jz) l()).F();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eg, android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        im imVarB = ((jz) l()).b();
        if (imVarB != null) {
            imVarB.setShowHideAnimationEnabled(true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eg, android.app.Activity
    protected void onStart() {
        super.onStart();
        ((jz) l()).R(true, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eg, android.app.Activity
    protected void onStop() {
        super.onStop();
        l().h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    protected final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        l().n(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void openOptionsMenu() {
        im imVarK = k();
        if (getWindow().hasFeature(0)) {
            if (imVarK == null || !imVarK.openOptionsMenu()) {
                super.openOptionsMenu();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity
    public void setContentView(int i) {
        fd();
        l().j(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((jz) l()).I = i;
    }

    @Override // defpackage.abi, android.app.Activity
    public final void setContentView(View view) {
        fd();
        l().k(view);
    }

    @Override // defpackage.abi, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        fd();
        l().l(view, layoutParams);
    }

    public void hd() {
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    protected void r() {
    }

    protected void s() {
    }

    public void m(nb nbVar) {
    }
}
