package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ektn implements ektj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ektj
    public final /* synthetic */ void a(ekrz ekrzVar, Iterator it, Object obj) {
        ekwr.b(ekrzVar.b, "non repeating key");
        if (!ekrzVar.c || ekty.a() <= 20) {
            ekrzVar.b(it, obj);
        } else {
            while (it.hasNext()) {
                obj.a(ekrzVar.a, it.next());
            }
        }
    }
}
