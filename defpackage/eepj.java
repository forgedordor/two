package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eepj extends eepe {
    public final eeph a;
    public final eepi b;
    public Drawable c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eepj(Context context, eeok eeokVar, eeph eephVar, eepi eepiVar) {
        super(context, eeokVar);
        this.a = eephVar;
        this.b = eepiVar;
        eepiVar.j = this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean a() {
        return this.k != null && eeoe.a(this.i.getContentResolver()) == 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0125 A[SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        boolean z;
        int i;
        int i2;
        List list;
        Drawable drawable;
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(this.p)) {
            return;
        }
        if (a() && (drawable = this.c) != null) {
            drawable.setBounds(getBounds());
            this.c.setTint(this.j.e[0]);
            this.c.draw(canvas);
            return;
        }
        canvas.save();
        eeph eephVar = this.a;
        Canvas canvas2 = canvas;
        eephVar.h(canvas2, getBounds(), f(), k(), j());
        eeok eeokVar = this.j;
        int i3 = eeokVar.i;
        int i4 = this.o;
        boolean z2 = (eeokVar instanceof eeps) || ((eeokVar instanceof eeow) && ((eeow) eeokVar).s);
        if (!z2 || i3 != 0) {
            z = false;
        } else if (eeokVar.c(false)) {
            i3 = 0;
            z = false;
        } else {
            i3 = 0;
            z = true;
        }
        if (z) {
            eephVar.f(canvas2, this.n, 0.0f, 1.0f, eeokVar.f, i4, 0);
        } else {
            if (z2) {
                List list2 = this.b.k;
                eepf eepfVar = (eepf) list2.get(0);
                eepf eepfVar2 = (eepf) list2.get(list2.size() - 1);
                if (eephVar instanceof eepk) {
                    Paint paint = this.n;
                    i = i3;
                    eephVar.f(canvas2, paint, 0.0f, eepfVar.a, eeokVar.f, i4, i);
                    eephVar.f(canvas2, paint, eepfVar2.b, 1.0f, eeokVar.f, i4, i);
                } else {
                    i = i3;
                    canvas2.save();
                    canvas2.rotate(eepfVar2.g);
                    eephVar.f(canvas2, this.n, eepfVar2.b, 1.0f + eepfVar.a, eeokVar.f, i4, i);
                    canvas2.restore();
                }
            }
            i2 = 0;
            while (true) {
                list = this.b.k;
                if (i2 < list.size()) {
                    canvas2.restore();
                    return;
                }
                eepf eepfVar3 = (eepf) list.get(i2);
                eepfVar3.f = g();
                eeph eephVar2 = eephVar;
                Canvas canvas3 = canvas2;
                Paint paint2 = this.n;
                eephVar2.e(canvas3, paint2, eepfVar3, this.o);
                if (i2 <= 0 || z || !z2) {
                    canvas2 = canvas3;
                    eephVar = eephVar2;
                } else {
                    int i5 = i4;
                    eephVar2.f(canvas3, paint2, ((eepf) list.get(i2 - 1)).b, eepfVar3.a, eeokVar.f, i5, i);
                    canvas2 = canvas3;
                    eephVar = eephVar2;
                    i4 = i5;
                }
                i2++;
            }
        }
        i = i3;
        i2 = 0;
        while (true) {
            list = this.b.k;
            if (i2 < list.size()) {
            }
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eepe
    public final boolean e(boolean z, boolean z2, boolean z3) {
        Drawable drawable;
        boolean zE = super.e(z, z2, z3);
        if (a() && (drawable = this.c) != null) {
            return drawable.setVisible(z, z2);
        }
        if (!isRunning()) {
            this.b.a();
        }
        if (z && z3) {
            this.b.d();
        }
        return zE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eepe, android.graphics.drawable.Drawable
    public final /* bridge */ /* synthetic */ int getOpacity() {
        return -3;
    }
}
