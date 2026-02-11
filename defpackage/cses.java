package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cses extends fcyz implements fdat {
    int a;
    final /* synthetic */ csev b;
    final /* synthetic */ cseu c;
    Object d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cses(fcxy fcxyVar, csev csevVar, cseu cseuVar) {
        super(2, fcxyVar);
        this.b = csevVar;
        this.c = cseuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cses) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0211  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objB;
        cryl crylVarA;
        csoe csoeVarH;
        Object objC;
        crun crunVar;
        boolean zF;
        cseu cseuVar;
        csev csevVar;
        boolean z;
        cryl crylVar;
        crun crunVar2;
        cses csesVar = this;
        fcyl fcylVar = fcyl.a;
        int i = csesVar.a;
        if (i == 0) {
            fctl.b(obj);
            csev csevVar2 = csesVar.b;
            eoff eoffVar = csevVar2.l;
            if (eoffVar != eoff.SPAM && eoffVar != eoff.NOT_SPAM) {
                return new csew(eykc.SKIPPED);
            }
            if (!csevVar2.j) {
                return new csew(eykc.SKIPPED);
            }
            cseu cseuVar2 = csesVar.c;
            csesVar.a = 1;
            csek csekVar = (csek) cseuVar2.c.b();
            csch cschVar = csevVar2.a;
            csdl csdlVar = csevVar2.b;
            eoeo eoeoVar = csevVar2.c;
            Integer num = csevVar2.d;
            objB = csek.b(csekVar, cschVar, csdlVar, eoeoVar, new Integer(num != null ? num.intValue() : 0), csevVar2.e, null, csevVar2.n, this, 96);
            csesVar = this;
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                crunVar2 = (crun) csesVar.d;
                cryl crylVar2 = (cryl) csesVar.e;
                fctl.b(obj);
                crylVar = crylVar2;
                cseu cseuVar3 = csesVar.c;
                csev csevVar3 = csesVar.b;
                crxy crxyVar = (crxy) cseuVar3.d.b();
                cspj cspjVar = csevVar3.a.r;
                csdl csdlVar2 = csevVar3.b;
                String str = csevVar3.n;
                String str2 = str != null ? "" : str;
                csdo csdoVar = csevVar3.m;
                eoff eoffVar2 = csevVar3.l;
                eoeo eoeoVar2 = csevVar3.c;
                Integer num2 = csevVar3.d;
                int iIntValue = num2 == null ? num2.intValue() : 0;
                eykc eykcVar = crunVar2.a;
                csdn csdnVar = crunVar2.b;
                String str3 = crunVar2.c;
                crylVar.getClass();
                auvw.k(crxyVar.c, null, null, new crxv(crxyVar, cspjVar, crylVar, csdlVar2, eoeoVar2, iIntValue, eoffVar2, csdoVar, eykcVar, csdnVar, str3, str2, null), 3);
                ekrw ekrwVarH = cseu.a.h();
                ekrwVarH.X(eksq.a, "BugleSpam");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(new ekrz("ConversationId", csnx.class, false, false), csevVar3.h);
                ekrdVar.X(new ekrz("MessageId", csnz.class, false, false), csevVar3.f);
                ekrdVar.X(new ekrz("Outcome", eoff.class, false, false), eoffVar2);
                ekrdVar.X(new ekrz("Score", csdo.class, false, false), csdoVar);
                ekrdVar.X(new ekrz("Source", csdl.class, false, false), csdlVar2);
                ekrdVar.X(new ekrz("Trigger", eoeo.class, false, false), eoeoVar2);
                ekrdVar.X(new ekrz("ReclassificationIndex", Integer.class, false, false), num2);
                ekrdVar.X(new ekrz("Action", eykc.class, false, false), eykcVar);
                ekrdVar.X(new ekrz("ActionContributors", csdn.class, false, false), csdnVar);
                ekrdVar.X(new ekrz("ClassificationSourceMetadata", String.class, false, false), str);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/spam/enforcement/SpamVerdictEnforcement", "logEnforcement", 435, "SpamVerdictEnforcement.kt")).o();
                return new csew(eykcVar);
            }
            csoe csoeVar = (csoe) csesVar.d;
            crylVarA = (cryl) csesVar.e;
            fctl.b(obj);
            csoeVarH = csoeVar;
            objC = obj;
            cryl crylVar3 = crylVarA;
            crunVar = (crun) objC;
            if (csds.a().booleanValue()) {
                zF = ((csea) csesVar.c.b.b()).f(csesVar.b.h, crunVar.a);
            } else {
                csny csnyVar = csesVar.b.a.a;
                if (csnyVar != null) {
                    cspf cspfVar = (cspf) csnyVar;
                    if (((csqg) cspfVar.c.b()).f(csof.a(cspfVar.g), crunVar.a)) {
                        zF = true;
                    }
                }
                zF = false;
            }
            cseuVar = csesVar.c;
            csevVar = csesVar.b;
            boolean z2 = csoeVarH != null;
            if (csoeVarH != null) {
                if (csds.a().booleanValue()) {
                    ((csqg) ((cspl) csevVar.a.r.a).a.b()).i(csoeVarH, crunVar.a, crunVar.b);
                } else {
                    ((csea) cseuVar.b.b()).i(csoeVarH, crunVar.a, crunVar.b);
                }
            }
            z = z2;
            csesVar.e = crylVar3;
            csesVar.d = crunVar;
            csesVar.a = 3;
            if (cseuVar.a(csevVar, crunVar.a, !z, zF, csesVar) != fcylVar) {
                crylVar = crylVar3;
                crunVar2 = crunVar;
                cseu cseuVar32 = csesVar.c;
                csev csevVar32 = csesVar.b;
                crxy crxyVar2 = (crxy) cseuVar32.d.b();
                cspj cspjVar2 = csevVar32.a.r;
                csdl csdlVar22 = csevVar32.b;
                String str4 = csevVar32.n;
                if (str4 != null) {
                }
                csdo csdoVar2 = csevVar32.m;
                eoff eoffVar22 = csevVar32.l;
                eoeo eoeoVar22 = csevVar32.c;
                Integer num22 = csevVar32.d;
                if (num22 == null) {
                }
                eykc eykcVar2 = crunVar2.a;
                csdn csdnVar2 = crunVar2.b;
                String str32 = crunVar2.c;
                crylVar.getClass();
                auvw.k(crxyVar2.c, null, null, new crxv(crxyVar2, cspjVar2, crylVar, csdlVar22, eoeoVar22, iIntValue, eoffVar22, csdoVar2, eykcVar2, csdnVar2, str32, str2, null), 3);
                ekrw ekrwVarH2 = cseu.a.h();
                ekrwVarH2.X(eksq.a, "BugleSpam");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                ekrdVar2.X(new ekrz("ConversationId", csnx.class, false, false), csevVar32.h);
                ekrdVar2.X(new ekrz("MessageId", csnz.class, false, false), csevVar32.f);
                ekrdVar2.X(new ekrz("Outcome", eoff.class, false, false), eoffVar22);
                ekrdVar2.X(new ekrz("Score", csdo.class, false, false), csdoVar2);
                ekrdVar2.X(new ekrz("Source", csdl.class, false, false), csdlVar22);
                ekrdVar2.X(new ekrz("Trigger", eoeo.class, false, false), eoeoVar22);
                ekrdVar2.X(new ekrz("ReclassificationIndex", Integer.class, false, false), num22);
                ekrdVar2.X(new ekrz("Action", eykc.class, false, false), eykcVar2);
                ekrdVar2.X(new ekrz("ActionContributors", csdn.class, false, false), csdnVar2);
                ekrdVar2.X(new ekrz("ClassificationSourceMetadata", String.class, false, false), str4);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/util/spam/enforcement/SpamVerdictEnforcement", "logEnforcement", 435, "SpamVerdictEnforcement.kt")).o();
                return new csew(eykcVar2);
            }
            return fcylVar;
        }
        fctl.b(obj);
        objB = obj;
        if (((Boolean) objB).booleanValue()) {
            return new csew(eykc.SKIPPED);
        }
        cseu cseuVar4 = csesVar.c;
        crxy crxyVar3 = (crxy) cseuVar4.d.b();
        csev csevVar4 = csesVar.b;
        cspj cspjVar3 = csevVar4.a.r;
        cryk crykVar = (cryk) crxyVar3.a.b();
        csdr csdrVar = cspjVar3.a;
        crylVarA = crykVar.a(csdrVar);
        if (csds.a().booleanValue()) {
            csdl csdlVar3 = csevVar4.b;
            csdo csdoVar3 = csevVar4.m;
            eoeo eoeoVar3 = csevVar4.c;
            Integer num3 = csevVar4.d;
            int iIntValue2 = num3 != null ? num3.intValue() : 0;
            eoff eoffVar3 = csevVar4.l;
            String str5 = csevVar4.n;
            cspl csplVar = (cspl) csdrVar;
            csoeVarH = ((csqg) csplVar.a.b()).h(csplVar.c, csdlVar3, csdoVar3, eoeoVar3, iIntValue2, eoffVar3, str5 == null ? "" : str5);
        } else {
            csea cseaVar = (csea) cseuVar4.b.b();
            csnz csnzVar = csevVar4.f;
            csdl csdlVar4 = csevVar4.b;
            csdo csdoVar4 = csevVar4.m;
            eoeo eoeoVar4 = csevVar4.c;
            Integer num4 = csevVar4.d;
            int iIntValue3 = num4 != null ? num4.intValue() : 0;
            eoff eoffVar4 = csevVar4.l;
            String str6 = csevVar4.n;
            csoeVarH = cseaVar.h(csnzVar, csdlVar4, csdoVar4, eoeoVar4, iIntValue3, eoffVar4, str6 == null ? "" : str6);
        }
        csesVar.e = crylVarA;
        csesVar.d = csoeVarH;
        csesVar.a = 2;
        objC = cseuVar4.c(csevVar4, csesVar);
        if (objC != fcylVar) {
            cryl crylVar32 = crylVarA;
            crunVar = (crun) objC;
            if (csds.a().booleanValue()) {
            }
            cseuVar = csesVar.c;
            csevVar = csesVar.b;
            if (csoeVarH != null) {
            }
            if (csoeVarH != null) {
            }
            z = z2;
            csesVar.e = crylVar32;
            csesVar.d = crunVar;
            csesVar.a = 3;
            if (cseuVar.a(csevVar, crunVar.a, !z, zF, csesVar) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cses csesVar = new cses(fcxyVar, this.b, this.c);
        csesVar.e = obj;
        return csesVar;
    }
}
