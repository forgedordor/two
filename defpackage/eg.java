package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* compiled from: PG */
/* loaded from: classes.dex */
public class eg extends abi implements kuk {
    boolean c;
    boolean d;
    final el a = new el(new ef(this));
    final lvn b = new lvn(this);
    boolean e = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eg() {
        U().b("android:support:lifecycle", new piw() { // from class: eb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.piw
            public final Bundle a() {
                eg egVar = this.a;
                egVar.hf();
                egVar.b.e(lva.ON_STOP);
                return new Bundle();
            }
        });
        hg(new lbz() { // from class: ec
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.lbz
            public final void accept(Object obj) {
                this.a.a.b();
            }
        });
        this.j.add(new lbz() { // from class: ed
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.lbz
            public final void accept(Object obj) {
                this.a.a.b();
            }
        });
        x(new adf() { // from class: ee
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.adf
            public final void a() {
                en enVar = this.a.a.a;
                enVar.e.s(enVar, enVar, null);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean fe(fr frVar, lvb lvbVar) {
        boolean zFe = false;
        for (ea eaVar : frVar.o()) {
            if (eaVar != null) {
                if (eaVar.X() != null) {
                    zFe |= fe(eaVar.I(), lvbVar);
                }
                gq gqVar = eaVar.aa;
                if (gqVar != null && ((lvn) gqVar.P()).c.a(lvb.d)) {
                    eaVar.aa.a.f(lvbVar);
                    zFe = true;
                }
                if (eaVar.Z.c.a(lvb.d)) {
                    eaVar.Z.f(lvbVar);
                    zFe = true;
                }
            }
        }
        return zFe;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fr a() {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String strConcat = String.valueOf(str).concat("  ");
        printWriter.print(strConcat);
        printWriter.print("mCreated=");
        printWriter.print(this.c);
        printWriter.print(" mResumed=");
        printWriter.print(this.d);
        printWriter.print(" mStopped=");
        printWriter.print(this.e);
        if (getApplication() != null) {
            lzg.a(this).d(strConcat, printWriter);
        }
        this.a.a().K(str, fileDescriptor, printWriter, strArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final View he(View view, String str, Context context, AttributeSet attributeSet) {
        return this.a.a.e.d.onCreateView(view, str, context, attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void hf() {
        while (fe(a(), lvb.c)) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        this.a.b();
        super.onActivityResult(i, i2, intent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, defpackage.hl, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.b.e(lva.ON_CREATE);
        this.a.a.e.x();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewHe = he(view, str, context, attributeSet);
        return viewHe == null ? super.onCreateView(view, str, context, attributeSet) : viewHe;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.a.a.e.y();
        this.b.e(lva.ON_DESTROY);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.a.a.e.Z(menuItem);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.d = false;
        this.a.a.e.E();
        this.b.e(lva.ON_PAUSE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        this.b.e(lva.ON_RESUME);
        this.a.a.e.G();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abi, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.a.b();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    protected void onResume() {
        el elVar = this.a;
        elVar.b();
        super.onResume();
        this.d = true;
        elVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    protected void onStart() {
        el elVar = this.a;
        elVar.b();
        super.onStart();
        this.e = false;
        if (!this.c) {
            this.c = true;
            elVar.a.e.v();
        }
        elVar.c();
        this.b.e(lva.ON_START);
        elVar.a.e.H();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.e = true;
        hf();
        this.a.a.e.J();
        this.b.e(lva.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewHe = he(null, str, context, attributeSet);
        return viewHe == null ? super.onCreateView(str, context, attributeSet) : viewHe;
    }

    @Deprecated
    public void h(ea eaVar) {
    }
}
