package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgvd implements ebla {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebla
    public final void a(ebqq ebqqVar) {
        if (((Boolean) dfpo.p().a.q.a()).booleanValue()) {
            String string = UUID.randomUUID().toString();
            ebot ebotVar = new ebot();
            ebotVar.a = new ebou(string);
            ebqqVar.q(ebotVar);
        }
    }
}
