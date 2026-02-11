package defpackage;

import com.google.android.libraries.inputmethod.emoji.search.EmojiSearchJniImpl;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnnx extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ dnny g;
    final /* synthetic */ String h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnnx(dnny dnnyVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = dnnyVar;
        this.h = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnnx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r4v0. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r4v5. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r4v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0177  */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x014e -> B:38:0x014f). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        etpd etpdVar;
        Iterator it;
        Object obj2;
        ArrayList arrayList;
        fcyl fcylVar = fcyl.a;
        if (this.f != 0) {
            ?? r0 = this.e;
            ?? r3 = this.d;
            ?? r4 = this.c;
            ?? r5 = this.b;
            obj2 = this.a;
            fctl.b(obj);
            ArrayList arrayList2 = r0;
            etpf etpfVar = r3;
            Iterator it2 = r4;
            dnmj dnmhVar = (dnmj) obj;
            if (dnmhVar == null) {
                String str = etpfVar.b;
                str.getClass();
                dnmhVar = new dnmh(new dnjr(str));
            }
            evtg evtgVar = etpfVar.c;
            evtgVar.getClass();
            arrayList2.add(new dnnt(dnmhVar, evtgVar));
            arrayList = r5;
            it = it2;
            if (it.hasNext()) {
                etpf etpfVar2 = (etpf) it.next();
                dnkk dnkkVar = ((dnny) obj2).a;
                String str2 = etpfVar2.b;
                str2.getClass();
                this.a = obj2;
                this.b = arrayList;
                this.c = it;
                this.d = etpfVar2;
                this.e = arrayList;
                this.f = 1;
                obj = dnkkVar.e(str2, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                r5 = arrayList;
                arrayList2 = arrayList;
                etpfVar = etpfVar2;
                it2 = it;
                dnmj dnmhVar2 = (dnmj) obj;
                if (dnmhVar2 == null) {
                }
                evtg evtgVar2 = etpfVar.c;
                evtgVar2.getClass();
                arrayList2.add(new dnnt(dnmhVar2, evtgVar2));
                arrayList = r5;
                it = it2;
                if (it.hasNext()) {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : arrayList) {
                        if (hashSet.add(((dnnt) obj3).a)) {
                            arrayList3.add(obj3);
                        }
                    }
                    return arrayList3;
                }
            }
        } else {
            fctl.b(obj);
            dnny dnnyVar = this.g;
            if (!dnnyVar.b.get()) {
                throw new IllegalStateException("Emoji search hasn't been enabled");
            }
            if (dnnyVar.c.get()) {
                if (dnnyVar.d.compareAndSet(false, true)) {
                    dnog dnogVar = dnnyVar.e;
                    fdil.d(dnogVar.b, null, null, new dnof(dnogVar, null), 3);
                }
                return fcvo.a;
            }
            etpb etpbVar = etpb.a;
            etpa etpaVar = (etpa) etpbVar.createBuilder();
            String str3 = this.h;
            etpaVar.copyOnWrite();
            etpb etpbVar2 = (etpb) etpaVar.instance;
            etpbVar2.a();
            etpbVar2.b.add(str3);
            etpb etpbVar3 = (etpb) etpaVar.build();
            etpd etpdVar2 = etpd.a;
            if (EmojiSearchJniImpl.b) {
                evtg evtgVar3 = etpbVar3.b;
                if (!evtgVar3.equals(EmojiSearchJniImpl.d) || (etpdVar = EmojiSearchJniImpl.e) == null) {
                    EmojiSearchJniImpl.d = evtgVar3;
                    etpa etpaVar2 = (etpa) etpbVar.createBuilder(etpbVar3);
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it3 = evtgVar3.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(((String) it3.next()).toLowerCase(Locale.US).trim().replaceAll("\\s+", " "));
                    }
                    etpaVar2.copyOnWrite();
                    etpb etpbVar4 = (etpb) etpaVar2.instance;
                    etpb etpbVar5 = etpb.a;
                    etpbVar4.a();
                    evpz.addAll(arrayList4, etpbVar4.b);
                    try {
                        etpdVar2 = (etpd) evsn.parseFrom(etpdVar2, EmojiSearchJniImpl.nativeSearch(((etpb) etpaVar2.build()).toByteArray()), evrr.a());
                    } catch (evtj e) {
                        ((ekrd) ((ekrd) ((ekrd) EmojiSearchJniImpl.a.i()).g(e)).h("com/google/android/libraries/inputmethod/emoji/search/EmojiSearchJniImpl", "search", 'z', "EmojiSearchJniImpl.java")).q("Failed to parse emoji search response");
                    }
                    EmojiSearchJniImpl.e = etpdVar2;
                } else {
                    etpdVar2 = etpdVar;
                }
            } else {
                ((ekrd) ((ekrd) EmojiSearchJniImpl.a.j()).h("com/google/android/libraries/inputmethod/emoji/search/EmojiSearchJniImpl", "search", 103, "EmojiSearchJniImpl.java")).q("filter() called before native library loaded.");
            }
            evtg evtgVar4 = etpdVar2.b;
            evtgVar4.getClass();
            dnny dnnyVar2 = this.g;
            ArrayList arrayList5 = new ArrayList(fcva.p(evtgVar4, 10));
            it = evtgVar4.iterator();
            obj2 = dnnyVar2;
            arrayList = arrayList5;
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnnx(this.g, this.h, fcxyVar);
    }
}
