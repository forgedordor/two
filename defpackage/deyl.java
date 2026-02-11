package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class deyl implements Consumer {
    public final /* synthetic */ ewmx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [deym.f(ewnf, j$.util.Optional):void, deym.g(ewnf, ewnf, long, j$.util.Optional, j$.util.Optional):void] */
    public /* synthetic */ deyl(ewmx ewmxVar) {
        this.a = ewmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void z(Object obj) {
        ewmx ewmxVar = this.a;
        String str = (String) obj;
        ewmxVar.copyOnWrite();
        ewng ewngVar = (ewng) ewmxVar.instance;
        ewng ewngVar2 = ewng.a;
        str.getClass();
        ewngVar.b |= 64;
        ewngVar.g = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
