package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akgi implements akfu {
    public final fdjx a;
    public final bbmo b;
    public final BugleConversationId c;
    public final anpj d;
    public cquc e;
    public final cqtq f;
    private final fdjx g;
    private final cqtp h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akgi(fdjx fdjxVar, fdjx fdjxVar2, cqtp cqtpVar, bbmo bbmoVar, fcsu fcsuVar, fcsu fcsuVar2, BugleConversationId bugleConversationId, anpj anpjVar, fcsu fcsuVar3) {
        this.g = fdjxVar;
        this.a = fdjxVar2;
        this.h = cqtpVar;
        this.b = bbmoVar;
        this.i = fcsuVar;
        this.j = fcsuVar2;
        this.c = bugleConversationId;
        this.d = anpjVar;
        this.k = fcsuVar3;
        this.f = cqtpVar.a(new akgc(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final bpov j(final ConversationIdType conversationIdType) {
        String[] strArr = bpoz.a;
        bpow bpowVar = new bpow(bpoz.a);
        bpowVar.A("loadPenpalState");
        bpowVar.k(new bpox((bpoy) new Function() { // from class: akfv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bpoy bpoyVar = (bpoy) obj;
                bpoyVar.ap(new dqpj("gemini.conversation_id", 1, Long.valueOf(barn.a(conversationIdType))));
                return bpoyVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }.apply(new bpoy())));
        return bpowVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        return this.f.a(new cqtk() { // from class: akfx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return anpiVar.a();
            }
        }, "PenpalObservableSupplier::register", "PenpalObservableSupplier::callback", "PenpalObservableSupplier::unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ eiju b() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju d() {
        return auvw.c(this.g, fcyi.a, fdjz.a, new akgg(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        if (r8 != r1) goto L21;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ConversationIdType conversationIdType, aoer aoerVar, fcxy fcxyVar) throws Throwable {
        akfz akfzVar;
        ConversationIdType conversationIdType2;
        cgst cgstVar;
        Object objB;
        if (fcxyVar instanceof akfz) {
            akfzVar = (akfz) fcxyVar;
            int i = akfzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akfzVar.d = i - Integer.MIN_VALUE;
            } else {
                akfzVar = new akfz(this, fcxyVar);
            }
        }
        Object obj = akfzVar.b;
        Object obj2 = fcyl.a;
        int i2 = akfzVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            cgst cgstVar2 = (cgst) ((Optional) this.i.b()).get();
            akfzVar.e = conversationIdType;
            akfzVar.a = cgstVar2;
            akfzVar.d = 1;
            Object objF = f(aoerVar, akfzVar);
            if (objF != obj2) {
                conversationIdType2 = conversationIdType;
                cgstVar = cgstVar2;
                obj = objF;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objB = ((fctk) obj).a;
            if (objB instanceof fctj) {
                return null;
            }
            return objB;
        }
        Object obj3 = akfzVar.a;
        conversationIdType2 = akfzVar.e;
        fctl.b(obj);
        cgstVar = obj3;
        akfzVar.e = null;
        akfzVar.a = null;
        akfzVar.d = 2;
        objB = cgstVar.b((axcm) obj, conversationIdType2, akfzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(aoer aoerVar, fcxy fcxyVar) throws Throwable {
        akga akgaVar;
        if (fcxyVar instanceof akga) {
            akgaVar = (akga) fcxyVar;
            int i = akgaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akgaVar.c = i - Integer.MIN_VALUE;
            } else {
                akgaVar = new akga(this, fcxyVar);
            }
        }
        Object objA = akgaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akgaVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            aubq aubqVarC = ((asqx) this.j.b()).c(((alqm) aoerVar.o().get()).o());
            awxo awxoVar = (awxo) this.k.b();
            aubqVarC.getClass();
            akgaVar.c = 1;
            objA = awxoVar.a(aubqVarC, akgaVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        awxn awxnVar = (awxn) objA;
        if (awxnVar != null) {
            return awxnVar.b();
        }
        throw new IllegalStateException("My identity not found while retrieving MyIdentityToken");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        akgd akgdVar;
        if (fcxyVar instanceof akgd) {
            akgdVar = (akgd) fcxyVar;
            int i = akgdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akgdVar.c = i - Integer.MIN_VALUE;
            } else {
                akgdVar = new akgd(this, fcxyVar);
            }
        }
        Object objC = akgdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akgdVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.d.b();
            akgdVar.c = 1;
            objC = fdxs.c(eijuVarB, akgdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (fdbq.f(((ResolvedRecipient) it.next()).g().o(), "+18339913448")) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v5, types: [aoer] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r17v0, types: [akgi] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ConversationIdType conversationIdType, aoer aoerVar, int i, fcxy fcxyVar) throws Throwable {
        akge akgeVar;
        bpov bpovVarJ;
        boolean zC;
        ConversationIdType conversationIdType2;
        Object obj;
        int i2;
        int i3;
        int i4;
        Object objG;
        int i5;
        int i6;
        Object objI;
        ConversationIdType conversationIdType3;
        int i7;
        int i8;
        boolean z;
        int i9;
        int i10;
        ?? r12;
        akgl akglVar;
        akgl akglVar2;
        if (fcxyVar instanceof akge) {
            akgeVar = (akge) fcxyVar;
            int i11 = akgeVar.k;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                akgeVar.k = i11 - Integer.MIN_VALUE;
            } else {
                akgeVar = new akge(this, fcxyVar);
            }
        }
        Object obj2 = akgeVar.i;
        fcyl fcylVar = fcyl.a;
        int i12 = akgeVar.k;
        int i13 = 1;
        if (i12 == 0) {
            fctl.b(obj2);
            bpovVarJ = j(conversationIdType);
            zC = bvdi.c(i);
            if (zC) {
                conversationIdType2 = conversationIdType;
                obj = aoerVar;
                i2 = 1;
                i3 = 1;
                i4 = 1;
                i5 = i13;
                i13 = 0;
                i6 = i2;
                bpovVarJ.getClass();
                akgeVar.a = conversationIdType2;
                akgeVar.b = obj;
                akgeVar.l = null;
                akgeVar.c = zC;
                akgeVar.d = i5;
                akgeVar.e = i4;
                akgeVar.f = i3;
                akgeVar.g = i6;
                akgeVar.h = i13;
                akgeVar.k = 2;
                objI = i(bpovVarJ, akgeVar);
                if (objI != fcylVar) {
                    return fcylVar;
                }
                boolean z2 = zC;
                conversationIdType3 = conversationIdType2;
                obj2 = objI;
                i7 = i13;
                i8 = i4;
                z = z2;
                i9 = i3;
                i10 = i5;
                r12 = obj;
                if (i10 != 0) {
                    if (z) {
                    }
                    return new akgk(akglVar);
                }
                return new akgk(akglVar2, (cgsr) obj2);
            }
            conversationIdType2 = conversationIdType;
            akgeVar.a = conversationIdType2;
            akgeVar.b = aoerVar;
            akgeVar.l = bpovVarJ;
            akgeVar.c = false;
            akgeVar.d = 1;
            akgeVar.e = 1;
            akgeVar.f = 1;
            akgeVar.g = 1;
            akgeVar.k = 1;
            objG = g(akgeVar);
            if (objG == fcylVar) {
                return fcylVar;
            }
            obj = aoerVar;
            i2 = 1;
            i3 = 1;
            i4 = 1;
            i5 = 1;
        } else {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    akglVar2 = (akgl) akgeVar.a;
                    fctl.b(obj2);
                    return new akgk(akglVar2, (cgsr) obj2);
                }
                i7 = akgeVar.h;
                i6 = akgeVar.g;
                i9 = akgeVar.f;
                i8 = akgeVar.e;
                i10 = akgeVar.d;
                z = akgeVar.c;
                Object obj3 = akgeVar.b;
                conversationIdType3 = (ConversationIdType) akgeVar.a;
                fctl.b(obj2);
                r12 = obj3;
                akglVar = (i10 != 0 || i8 == 0 || i9 == 0) ? akgl.HIDDEN : i6 == 0 ? akgl.TOS_NOT_CONSENTED : ((z || i7 != 0) && ((Boolean) obj2).booleanValue()) ? akgl.ON : akgl.OFF;
                if (z || !((Boolean) ((cczi) crbf.aF.get()).e()).booleanValue()) {
                    return new akgk(akglVar);
                }
                if (akglVar != akgl.ON) {
                    return new akgk(akglVar);
                }
                akgeVar.a = akglVar;
                akgeVar.b = null;
                akgeVar.k = 3;
                Object objE = e(conversationIdType3, r12, akgeVar);
                if (objE == fcylVar) {
                    return fcylVar;
                }
                akglVar2 = akglVar;
                obj2 = objE;
                return new akgk(akglVar2, (cgsr) obj2);
            }
            i2 = akgeVar.g;
            i3 = akgeVar.f;
            i4 = akgeVar.e;
            i5 = akgeVar.d;
            zC = akgeVar.c;
            bpovVarJ = akgeVar.l;
            obj = akgeVar.b;
            ConversationIdType conversationIdType4 = (ConversationIdType) akgeVar.a;
            fctl.b(obj2);
            objG = obj2;
            conversationIdType2 = conversationIdType4;
        }
        if (!((Boolean) objG).booleanValue()) {
            i13 = i5;
            i5 = i13;
            i13 = 0;
        }
        i6 = i2;
        bpovVarJ.getClass();
        akgeVar.a = conversationIdType2;
        akgeVar.b = obj;
        akgeVar.l = null;
        akgeVar.c = zC;
        akgeVar.d = i5;
        akgeVar.e = i4;
        akgeVar.f = i3;
        akgeVar.g = i6;
        akgeVar.h = i13;
        akgeVar.k = 2;
        objI = i(bpovVarJ, akgeVar);
        if (objI != fcylVar) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(bpov bpovVar, fcxy fcxyVar) throws Throwable {
        akgh akghVar;
        boolean z;
        if (fcxyVar instanceof akgh) {
            akghVar = (akgh) fcxyVar;
            int i = akghVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akghVar.c = i - Integer.MIN_VALUE;
            } else {
                akghVar = new akgh(this, fcxyVar);
            }
        }
        Object objC = akghVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akghVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarX = bpovVar.x();
            eijuVarX.getClass();
            akghVar.c = 1;
            objC = fdxs.c(eijuVarX, akghVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        bpod bpodVar = (bpod) fcva.Y((List) objC);
        if (bpodVar != null) {
            bpodVar.aA(1, "desired_gemini_state");
            z = bpodVar.b;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
