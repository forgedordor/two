package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akbc implements akbe {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/BugleDestinationConversationMatcher");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final aqnz e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcyh i;
    private final fdjx j;
    private final aqnw k;
    private final aqob l;
    private final aqnx m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akbc(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcyh fcyhVar, fdjx fdjxVar, aqnw aqnwVar, aqnz aqnzVar, aqob aqobVar, aqnx aqnxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        aqnwVar.getClass();
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.b = fcsuVar3;
        this.c = fcsuVar4;
        this.d = fcsuVar5;
        this.h = fcsuVar6;
        this.i = fcyhVar;
        this.j = fdjxVar;
        this.k = aqnwVar;
        this.e = aqnzVar;
        this.l = aqobVar;
        this.m = aqnxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object i(bojh bojhVar, awjl awjlVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.i), new akbb(null, this, bojhVar, awjlVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akbe
    public final eiju a(awjl awjlVar) {
        awjlVar.getClass();
        return auvw.c(this.j, fcyi.a, fdjz.a, new akat(this, awjlVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akbe
    public final eiju b(awjl awjlVar, ajsm ajsmVar) {
        awjlVar.getClass();
        ajsmVar.getClass();
        return auvw.c(this.j, fcyi.a, fdjz.a, new akav(this, awjlVar, ajsmVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ce, code lost:
    
        if (i(r10, r8, r0) != r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(awjb awjbVar, ajsm ajsmVar, fcxy fcxyVar) throws Throwable {
        akal akalVar;
        awjb awjbVar2;
        final baqz baqzVar;
        awjb awjbVar3;
        bojh bojhVar;
        if (fcxyVar instanceof akal) {
            akalVar = (akal) fcxyVar;
            int i = akalVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akalVar.d = i - Integer.MIN_VALUE;
            } else {
                akalVar = new akal(this, fcxyVar);
            }
        }
        Object objC = akalVar.b;
        Object obj = fcyl.a;
        int i2 = akalVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            baqz baqzVarZ = bara.z();
            baqzVarZ.k(false);
            baqzVarZ.l(false);
            baqzVarZ.x(new cnqj());
            akalVar.a = awjbVar;
            akalVar.e = ajsmVar;
            akalVar.f = (bake) baqzVarZ;
            akalVar.d = 1;
            Object objH = h(awjbVar, akalVar);
            if (objH != obj) {
                awjbVar2 = awjbVar;
                baqzVar = baqzVarZ;
                objC = objH;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bojhVar = (bojh) akalVar.a;
                fctl.b(objC);
                ConversationIdType conversationIdTypeC = bojhVar.C();
                conversationIdTypeC.getClass();
                return conversationIdTypeC;
            }
            awjbVar3 = (awjb) akalVar.a;
            fctl.b(objC);
            bojh bojhVar2 = (bojh) objC;
            if (!this.k.a()) {
                bojhVar2.getClass();
                awjl awjlVar = awjbVar3.a;
                akalVar.a = bojhVar2;
                akalVar.d = 3;
            }
            bojhVar = bojhVar2;
            ConversationIdType conversationIdTypeC2 = bojhVar.C();
            conversationIdTypeC2.getClass();
            return conversationIdTypeC2;
        }
        baqzVar = akalVar.f;
        ajsmVar = akalVar.e;
        awjbVar2 = (awjb) akalVar.a;
        fctl.b(objC);
        baqzVar.p(fcva.b(objC));
        baqzVar.g(ajsmVar);
        if (this.k.a()) {
            baqzVar.j(awjbVar2.a);
        }
        eiju eijuVarM = ((avpc) this.g.b()).m(awjbVar2.c, new fcsu() { // from class: akak
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fcsu
            public final Object b() {
                return baqzVar.y();
            }
        });
        eijuVarM.getClass();
        akalVar.a = awjbVar2;
        akalVar.e = null;
        akalVar.f = null;
        akalVar.d = 2;
        objC = fdxs.c(eijuVarM, akalVar);
        if (objC != obj) {
            awjbVar3 = awjbVar2;
            bojh bojhVar22 = (bojh) objC;
            if (!this.k.a()) {
            }
            bojhVar = bojhVar22;
            ConversationIdType conversationIdTypeC22 = bojhVar.C();
            conversationIdTypeC22.getClass();
            return conversationIdTypeC22;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (r9 != r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        if (r9 != r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(awjl awjlVar, fcxy fcxyVar) throws Throwable {
        akam akamVar;
        ConversationIdType conversationIdType;
        if (fcxyVar instanceof akam) {
            akamVar = (akam) fcxyVar;
            int i = akamVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akamVar.c = i - Integer.MIN_VALUE;
            } else {
                akamVar = new akam(this, fcxyVar);
            }
        }
        Object objA = akamVar.a;
        Object obj = fcyl.a;
        int i2 = akamVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (((eoth) ((aqnk) this.l).a.b()).a("bugle.handle_duplicate_destination_token")) {
                akamVar.d = awjlVar;
                akamVar.c = 1;
                objA = eicj.a(this.i, new akaq(this, awjlVar, null), akamVar);
            } else {
                akamVar.d = awjlVar;
                akamVar.c = 2;
                objA = fdin.a(eicg.a(this.i), new akar(null, awjlVar, this), akamVar);
            }
        }
        if (i2 == 1) {
            awjlVar = akamVar.d;
            fctl.b(objA);
            conversationIdType = (ConversationIdType) objA;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return objA;
            }
            awjlVar = akamVar.d;
            fctl.b(objA);
            conversationIdType = (ConversationIdType) objA;
        }
        if (conversationIdType != null) {
            return conversationIdType;
        }
        akamVar.d = null;
        akamVar.c = 3;
        Object objF = f(awjlVar, akamVar);
        return objF == obj ? obj : objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(awjb awjbVar, fcxy fcxyVar) throws Throwable {
        akan akanVar;
        if (fcxyVar instanceof akan) {
            akanVar = (akan) fcxyVar;
            int i = akanVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akanVar.c = i - Integer.MIN_VALUE;
            } else {
                akanVar = new akan(this, fcxyVar);
            }
        }
        Object objC = akanVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akanVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarG = ((avpc) this.g.b()).g(awjbVar.c);
            akanVar.c = 1;
            objC = fdxs.c(eijuVarG, akanVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        bojh bojhVar = (bojh) objC;
        ((ains) this.b.b()).e("Bugle.Cme.Destination.Conversation.Match.Fallback", bojhVar == null ? 5 : (!this.e.a() || bojhVar.B() == null) ? 4 : 8);
        return bojhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0086, code lost:
    
        if (r11 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0096, code lost:
    
        if (r11 != r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a5, code lost:
    
        if (i(r10, r11, r0) != r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(awjl awjlVar, fcxy fcxyVar) throws Throwable {
        akao akaoVar;
        bojh bojhVar;
        bojh bojhVar2;
        if (fcxyVar instanceof akao) {
            akaoVar = (akao) fcxyVar;
            int i = akaoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akaoVar.d = i - Integer.MIN_VALUE;
            } else {
                akaoVar = new akao(this, fcxyVar);
            }
        }
        Object objE = akaoVar.b;
        Object obj = fcyl.a;
        int i2 = akaoVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            awjh awjhVar = (awjh) this.f.b();
            akaoVar.a = awjlVar;
            akaoVar.d = 1;
            objE = awjhVar.e(awjlVar, akaoVar);
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            awjlVar = (awjl) akaoVar.a;
            fctl.b(objE);
        } else if (i2 == 2) {
            awjlVar = (awjl) akaoVar.a;
            fctl.b(objE);
            bojhVar = (bojh) objE;
            bojh bojhVar3 = bojhVar;
            awjl awjlVar2 = awjlVar;
            bojhVar2 = bojhVar3;
            if (bojhVar2 != null) {
            }
            if (bojhVar2 != null) {
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bojhVar2 = (bojh) akaoVar.a;
                fctl.b(objE);
                if (bojhVar2 != null) {
                    return bojhVar2.C();
                }
                return null;
            }
            awjlVar = (awjl) akaoVar.a;
            fctl.b(objE);
            bojhVar = (bojh) objE;
            bojh bojhVar32 = bojhVar;
            awjl awjlVar22 = awjlVar;
            bojhVar2 = bojhVar32;
            if (bojhVar2 != null) {
                akaoVar.a = bojhVar2;
                akaoVar.d = 4;
            }
            if (bojhVar2 != null) {
            }
        }
        awjb awjbVar = (awjb) objE;
        if (awjbVar.b == awja.c) {
            akaoVar.a = awjlVar;
            akaoVar.d = 2;
            objE = fdin.a(eicg.a(this.i), new akaw(null, this, awjbVar), akaoVar);
        } else {
            akaoVar.a = awjlVar;
            akaoVar.d = 3;
            objE = e(awjbVar, akaoVar);
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(awjl awjlVar, ajsm ajsmVar, fcxy fcxyVar) throws Throwable {
        akau akauVar;
        awjb awjbVar;
        ConversationIdType conversationIdType;
        if (fcxyVar instanceof akau) {
            akauVar = (akau) fcxyVar;
            int i = akauVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                akauVar.e = i - Integer.MIN_VALUE;
            } else {
                akauVar = new akau(this, fcxyVar);
            }
        }
        Object objE = akauVar.c;
        Object obj = fcyl.a;
        int i2 = akauVar.e;
        if (i2 == 0) {
            fctl.b(objE);
            awjh awjhVar = (awjh) this.f.b();
            akauVar.a = awjlVar;
            akauVar.b = ajsmVar;
            akauVar.e = 1;
            objE = awjhVar.e(awjlVar, akauVar);
            if (objE != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objE);
                return objE;
            }
            awjbVar = (awjb) akauVar.b;
            ajsmVar = (ajsm) akauVar.a;
            fctl.b(objE);
            conversationIdType = (ConversationIdType) objE;
            if (conversationIdType == null) {
                return conversationIdType;
            }
            akauVar.a = null;
            akauVar.b = null;
            akauVar.e = 3;
            Object objC = c(awjbVar, ajsmVar, akauVar);
            return objC == obj ? obj : objC;
        }
        ajsmVar = (ajsm) akauVar.b;
        awjlVar = (awjl) akauVar.a;
        fctl.b(objE);
        awjb awjbVar2 = (awjb) objE;
        if (awjbVar2.b == awja.c) {
            throw new IllegalArgumentException("Conversation creation not supported for GROUP type.");
        }
        akauVar.a = ajsmVar;
        akauVar.b = awjbVar2;
        akauVar.e = 2;
        Object objD = d(awjlVar, akauVar);
        if (objD != obj) {
            objE = objD;
            awjbVar = awjbVar2;
            conversationIdType = (ConversationIdType) objE;
            if (conversationIdType == null) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r8 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r8 != r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0081, code lost:
    
        if (r8 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(awjb awjbVar, fcxy fcxyVar) throws Throwable {
        akaz akazVar;
        aubq aubqVar;
        if (fcxyVar instanceof akaz) {
            akazVar = (akaz) fcxyVar;
            int i = akazVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akazVar.c = i - Integer.MIN_VALUE;
            } else {
                akazVar = new akaz(this, fcxyVar);
            }
        }
        Object objA = akazVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akazVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (this.m.a()) {
                awjh awjhVar = (awjh) this.f.b();
                awjl awjlVar = awjbVar.a;
                akazVar.c = 1;
                objA = awjhVar.i(awjlVar, akazVar);
            } else {
                awjf awjfVarA = ((awjd) this.h.b()).a(awjbVar);
                akazVar.c = 2;
                objA = awjfVarA.a(akazVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objA);
            aubqVar = (aubq) objA;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                objA.getClass();
                return objA;
            }
            fctl.b(objA);
            aubqVar = (aubq) objA;
        }
        fcyh fcyhVar = this.i;
        akba akbaVar = new akba(this, aubqVar, null);
        akazVar.c = 3;
        objA = eicj.a(fcyhVar, akbaVar, akazVar);
    }
}
