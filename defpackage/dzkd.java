package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dzkd implements dzjv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final dzkc g() {
        dzjx dzjxVar = new dzjx();
        dzjxVar.c(new dzke() { // from class: dzkb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dzke
            public final feeg d() {
                return null;
            }
        });
        dzjxVar.b = 1;
        dzjxVar.a = (byte) 1;
        return dzjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzjv
    public final /* synthetic */ int a() {
        return Alert.DURATION_SHOW_INDEFINITELY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzjv
    public final /* synthetic */ fcsu b() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dzjv
    public final boolean c() {
        return e() == 3;
    }

    public abstract dzke d();

    public abstract int e();

    public abstract void f();
}
