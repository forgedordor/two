package defpackage;

import java.io.InputStream;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rfr implements rfi {
    public final rpg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rfr(InputStream inputStream, rig rigVar) {
        rpg rpgVar = new rpg(inputStream, rigVar);
        this.a = rpgVar;
        rpgVar.mark(5242880);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rfi
    public final void b() {
        this.a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a()Ljava/lang/Object; */
    @Override // defpackage.rfi
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InputStream a() {
        rpg rpgVar = this.a;
        rpgVar.reset();
        return rpgVar;
    }
}
