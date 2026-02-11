package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
public abstract class aiir {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static aiiq d() {
        aiij aiijVar = new aiij();
        aiijVar.a = new Supplier() { // from class: aiip
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return true;
            }
        };
        return aiijVar;
    }

    public abstract int a();

    public abstract String b();

    public abstract Supplier c();
}
