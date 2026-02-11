package defpackage;

import android.content.Context;
import android.support.v7.widget.ActionBarContextView;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kr extends nb implements oa {
    public final oc a;
    public na b;
    final /* synthetic */ ks c;
    private final Context f;
    private WeakReference g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kr(ks ksVar, Context context, na naVar) {
        this.c = ksVar;
        this.f = context;
        this.b = naVar;
        oc ocVar = new oc(context);
        ocVar.D();
        this.a = ocVar;
        ocVar.b = this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oa
    public final void H(oc ocVar) {
        if (this.b == null) {
            return;
        }
        g();
        this.c.e.o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.oa
    public final boolean L(oc ocVar, MenuItem menuItem) {
        na naVar = this.b;
        if (naVar != null) {
            return naVar.b(this, menuItem);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final Menu a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final MenuInflater b() {
        return new ni(this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final View c() {
        WeakReference weakReference = this.g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final CharSequence d() {
        return this.c.e.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final CharSequence e() {
        return this.c.e.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final void f() {
        ks ksVar = this.c;
        if (ksVar.g != this) {
            return;
        }
        if (ks.d(ksVar.l, ksVar.m, false)) {
            this.b.a(this);
        } else {
            ksVar.h = this;
            ksVar.i = this.b;
        }
        this.b = null;
        ksVar.a(false);
        ActionBarContextView actionBarContextView = ksVar.e;
        if (actionBarContextView.i == null) {
            actionBarContextView.i();
        }
        ksVar.b.k(ksVar.o);
        ksVar.g = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final void g() {
        if (this.c.g != this) {
            return;
        }
        oc ocVar = this.a;
        ocVar.s();
        try {
            this.b.d(this, ocVar);
        } finally {
            this.a.r();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final void h(View view) {
        this.c.e.j(view);
        this.g = new WeakReference(view);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final void i(int i) {
        j(this.c.a.getResources().getString(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final void j(CharSequence charSequence) {
        this.c.e.k(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final void k(int i) {
        l(this.c.a.getResources().getString(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final void l(CharSequence charSequence) {
        this.c.e.l(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final void m(boolean z) {
        this.e = z;
        this.c.e.m(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nb
    public final boolean n() {
        return this.c.e.j;
    }
}
