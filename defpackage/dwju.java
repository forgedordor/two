package defpackage;

import j$.time.Instant;
import java.io.Serializable;
import java.security.KeyPair;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dwju implements Serializable {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dwjs a() {
        dwml dwmlVar = new dwml();
        dwmlVar.a = dwkm.a;
        return dwmlVar;
    }

    public abstract dwjt b();

    public abstract ekgb c();

    public abstract Instant d();

    public abstract Instant e();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final KeyPair f() {
        return b().a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int g() {
        return b().b();
    }
}
