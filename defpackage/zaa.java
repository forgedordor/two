package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
@fcsv
/* loaded from: classes2.dex */
public final class zaa implements yyr {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl");
    private final ConversationId A;
    private final fdpl B;
    private final arqu C;
    private final fcsu D;
    private final fdpl E;
    private final fdpl F;
    private final AtomicReference G;
    private final List H;
    private final List I;
    private boolean J;
    private zqk K;
    private final yil L;
    public final Context b;
    public final fdjx c;
    public final fdpl d;
    public final zqm e;
    public final ahax f;
    public final zvo g;
    public final fcsu h;
    public final fcsu i;
    public final arxn j;
    public final lwn k;
    public final fcsu l;
    public final dnuy m;
    public final dnvi n;
    public final dnwx o;
    public final fduf p;
    public MessageId q;
    public final abvd r;
    public final angl s;
    public final angl t;
    private final fdjx u;
    private final zvz v;
    private final Map w;
    private final ahay x;
    private final zuf y;
    private final fcsu z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zaa(Context context, fdjx fdjxVar, fdjx fdjxVar2, fdpl fdplVar, yil yilVar, zqm zqmVar, zvz zvzVar, Map map, ahay ahayVar, ahax ahaxVar, zvo zvoVar, zuf zufVar, fcsu fcsuVar, cqdr cqdrVar, fcsu fcsuVar2, ConversationId conversationId, fdpl fdplVar2, arqu arquVar, fcsu fcsuVar3, arxn arxnVar, lwn lwnVar, Optional optional, Optional optional2, Optional optional3, Optional optional4, fcsu fcsuVar4, fcsu fcsuVar5) {
        context.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        yilVar.getClass();
        zqmVar.getClass();
        zvzVar.getClass();
        ahayVar.getClass();
        ahaxVar.getClass();
        zvoVar.getClass();
        zufVar.getClass();
        cqdrVar.getClass();
        conversationId.getClass();
        fdplVar2.getClass();
        fcsuVar3.getClass();
        arxnVar.getClass();
        optional.getClass();
        optional2.getClass();
        optional4.getClass();
        fcsuVar4.getClass();
        this.b = context;
        this.c = fdjxVar;
        this.u = fdjxVar2;
        this.d = fdplVar;
        this.L = yilVar;
        this.e = zqmVar;
        this.v = zvzVar;
        this.w = map;
        this.x = ahayVar;
        this.f = ahaxVar;
        this.g = zvoVar;
        this.y = zufVar;
        this.h = fcsuVar;
        this.z = fcsuVar2;
        this.A = conversationId;
        this.B = fdplVar2;
        this.C = arquVar;
        this.i = fcsuVar3;
        this.j = arxnVar;
        this.k = lwnVar;
        this.l = fcsuVar4;
        this.D = fcsuVar5;
        dnuy dnuyVar = (dnuy) fdct.b(optional3);
        this.m = dnuyVar;
        dnvi dnviVar = (dnvi) fdct.b(optional4);
        this.n = dnviVar;
        this.r = (abvd) fdct.b(optional);
        this.o = (dnwx) fdct.b(optional2);
        fdui fduiVar = new fdui(new yzc(this, null));
        this.E = fduiVar;
        this.F = (!crbf.e() || dnviVar == null || dnuyVar == null) ? new fdui(new yzq(null)) : arquVar.a() ? conversationId instanceof PenpalBotConversationId ? new fdui(new yzk(null)) : fdsn.a(fduiVar, new yzm(this, null)) : fdsn.a(new fdua(fduiVar, fdplVar2, new yzn(null)), new yzp(this, null));
        this.G = new AtomicReference(null);
        this.p = fdvf.a(false);
        angl anglVarA = anhp.a("👍");
        this.s = anglVarA;
        angl anglVarA2 = anhp.a("👎");
        this.t = anglVarA2;
        this.H = fcva.i(anglVarA, anhp.a("❤️"), anhp.a("😂"), anhp.a("😮"), anhp.a("😢"), anhp.a("😡"), anglVarA2);
        this.I = fcva.i(anglVarA, anglVarA2, anhp.a("❤️"), anhp.a("😂"), anhp.a("😮"), anhp.a("😢"), anhp.a("😡"));
        if (crbf.e() && dnviVar != null && fdbq.f(lwnVar.b("has_pending_emotify_result"), true)) {
            auvw.k(fdjxVar, null, null, new yza(this, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String m(String str, boolean z) {
        String string = this.b.getString(true != z ? R.string.reaction_selection_content_description : R.string.selected_reaction_selection_content_description, str);
        string.getClass();
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void n(fduf fdufVar, MessageId messageId, Long l, anho anhoVar, anhj anhjVar, boolean z, boolean z2, boolean z3) {
        anhj anhjVar2 = anhoVar != null ? anhoVar.a : null;
        ckmc ckmcVar = anhjVar2 == null ? ckmc.ADD_REACTION : fdbq.f(anhjVar2, anhjVar) ? ckmc.REMOVE_REACTION : ckmc.REPLACE_REACTION;
        ckmn ckmnVar = z2 ? ckmn.CUSTOM_REACTION_PICKER : ckmn.REACTION_BAR;
        fhaz fhazVarA = cqdr.a();
        if (fcwm.d(ckmc.ADD_REACTION, ckmc.REPLACE_REACTION).contains(ckmcVar)) {
            zuf zufVar = this.y;
            fhazVarA.getClass();
            zufVar.a(fhazVarA);
        }
        this.g.d(ckmcVar, ckmnVar, l);
        if (z3) {
            h();
        } else {
            g(fdufVar, false, l);
            this.e.b();
        }
        fhazVarA.getClass();
        o(ckmcVar, messageId, anhjVar, ckmnVar, fhazVarA, anhoVar != null ? anhoVar.b : null, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(ckmc ckmcVar, MessageId messageId, anhj anhjVar, ckmn ckmnVar, fhaz fhazVar, angn angnVar, boolean z) {
        auvw.k(this.u, null, null, new yzy(ckmcVar, (ajmh) this.z.b(), messageId, anhjVar, ckmnVar, fhazVar, angnVar, this, null), 3);
        if (ckmcVar != ckmc.REMOVE_REACTION) {
            auvw.k(this.c, null, null, new yzz(z, anhjVar, this, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yyr
    public final auyl a(yyq yyqVar) {
        zqk zqkVar = yyqVar.c;
        if (zqkVar.a && zqkVar.b == zqx.b && zqkVar.d) {
            if (zqkVar != this.K) {
                this.J = false;
                this.K = zqkVar;
            }
            fduf fdufVarA = fdvf.a(Boolean.valueOf(this.J));
            zvz zvzVar = this.v;
            ajlt ajltVar = yyqVar.a;
            fdpl fdplVarA = zvzVar.a(ajltVar, ckmx.a());
            Long lQ = ajltVar.q();
            fdce fdceVar = new fdce();
            fdceVar.a = fdbq.f(this.q, ajltVar.b());
            this.q = ajltVar.b();
            ahay ahayVar = this.x;
            yil yilVar = this.L;
            fdpl fdplVar = this.F;
            fdpl fdplVar2 = this.E;
            fdpl fdplVar3 = this.B;
            return auyp.b(auyf.b(fdplVarA, fdufVarA, ahayVar.f(), yilVar.d, fdplVar, fdplVar2, fdplVar3, new yzb(this, yyqVar, fdufVarA, lQ, fdceVar, null)), null);
        }
        MessageId messageId = this.q;
        ajlt ajltVar2 = yyqVar.a;
        if (fdbq.f(messageId, ajltVar2.b())) {
            this.q = null;
        }
        if (((Boolean) this.l.b()).booleanValue()) {
            if (yyqVar.e && (ajltVar2.g() instanceof amvy)) {
                fdpl fdplVarA2 = this.v.a(ajltVar2, ckmx.a());
                Long lQ2 = ajltVar2.q();
                if (!fdbq.f(ajltVar2.b(), this.G.getAndSet(ajltVar2.b()))) {
                    this.p.f(false);
                }
                fduf fdufVar = this.p;
                fduf fdufVar2 = ((zqi) this.D.b()).e;
                ahay ahayVar2 = this.x;
                yil yilVar2 = this.L;
                fdpl fdplVar4 = this.E;
                fdpl fdplVar5 = this.B;
                return auyp.b(auyf.b(fdufVar, fdufVar2, fdplVarA2, ahayVar2.f(), yilVar2.d, fdplVar4, fdplVar5, new yzh(this, yyqVar, lQ2, null)), null);
            }
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleReactions");
            ekrd ekrdVar = (ekrd) ekrwVarE;
            ekrdVar.X(cqnc.c, ajltVar2.b());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl", "createUiDataFlow", 262, "ReactionsBarPopupUiAdapterImpl.kt")).q("Reaction bar not auto revealed because the message is not a latest incoming photo/video");
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [dkxy] */
    public final dkny b(final yyq yyqVar, final fduf fdufVar, final Long l, final anho anhoVar, Integer num, int i, boolean z, final boolean z2, final boolean z3) {
        Context context;
        dkya dkyaVar;
        final zaa zaaVar = this;
        Context context2 = zaaVar.b;
        final ajlt ajltVar = yyqVar.a;
        final MessageId messageIdB = ajltVar.b();
        List listF = zaaVar.f(ajltVar);
        boolean z4 = false;
        if (context2.getResources().getBoolean(R.bool.use_smaller_reactions_bar)) {
            listF = listF.subList(0, listF.size() - 1);
        }
        ArrayList arrayList = new ArrayList(fcva.p(listF, 10));
        Iterator it = listF.iterator();
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (!it.hasNext()) {
                dkzd dkzdVar = new dkzd(arrayList, num, new fdae() { // from class: yyv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ajlt ajltVar2 = yyqVar.a;
                        final MessageId messageIdB2 = ajltVar2.b();
                        boolean z5 = false;
                        if (crbf.e() && !z2) {
                            z5 = true;
                        }
                        final boolean z6 = z5;
                        final boolean z7 = z3;
                        final anho anhoVar2 = anhoVar;
                        final Long l2 = l;
                        final fduf fdufVar2 = fdufVar;
                        final zaa zaaVar2 = this.a;
                        final boolean zB = yji.b(ajltVar2);
                        zaaVar2.g.b(l2);
                        zaaVar2.f.e(new fdap() { // from class: yyu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                ahat ahatVar = (ahat) obj;
                                ahatVar.getClass();
                                return new aaam(new hxd(1106880446, true, new yzv(zaaVar2, fdufVar2, messageIdB2, l2, anhoVar2, zB, z7, ahatVar, z6)));
                            }
                        });
                        return fctx.a;
                    }
                }, new dkzc(crbf.e() && z && !z2), new fdae() { // from class: yyw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        final MessageId messageIdB2 = yyqVar.a.b();
                        final zaa zaaVar2 = this.a;
                        abvd abvdVar = zaaVar2.r;
                        if (abvdVar != null) {
                            abvdVar.a(dnwy.a);
                        }
                        final boolean z5 = z3;
                        final fduf fdufVar2 = fdufVar;
                        final Long l2 = l;
                        zaaVar2.f.e(new fdap() { // from class: yyy
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                ahat ahatVar = (ahat) obj;
                                ahatVar.getClass();
                                return new aaam(new hxd(-590531645, true, new yzg(ahatVar, zaaVar2, l2, messageIdB2, fdufVar2, z5)));
                            }
                        });
                        return fctx.a;
                    }
                });
                zqy zqyVar = yyqVar.c.c;
                int i4 = zqyVar != null ? zqyVar.a : 0;
                int iOrdinal = yyqVar.b.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        i3 = 2;
                        if (iOrdinal != 2) {
                            throw new fctg();
                        }
                    } else {
                        i3 = 3;
                    }
                }
                return new dkny(dkzdVar, new dknx(i4, i, i3), new fdae() { // from class: yyx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        boolean z5 = z3;
                        zaa zaaVar2 = this;
                        if (z5) {
                            zaaVar2.h();
                        } else {
                            zaaVar2.g(fdufVar, true, l);
                        }
                        return fctx.a;
                    }
                });
            }
            Object next = it.next();
            int i5 = i2 + 1;
            if (i2 < 0) {
                fcva.m();
            }
            final anhj anhjVar = (anhj) next;
            boolean z5 = (num == null || num.intValue() != i2) ? z4 : true;
            if (anhjVar instanceof angl) {
                Object obj = zaaVar.w.get(((angl) anhjVar).a);
                obj.getClass();
                yyb yybVar = (yyb) obj;
                qrz qrzVar = yybVar.a;
                String string = context2.getString(yybVar.b);
                string.getClass();
                context = context2;
                dkyaVar = new dkxy(qrzVar, zaaVar.m(string, z5), new fdae() { // from class: yys
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        this.a.n(fdufVar, messageIdB, l, anhoVar, anhjVar, yji.b(ajltVar), false, z3);
                        return fctx.a;
                    }
                });
            } else {
                context = context2;
                if (!(anhjVar instanceof angp)) {
                    throw new fctg();
                }
                angp angpVar = (angp) anhjVar;
                dkyaVar = new dkya(angpVar.b(), zaaVar.m(angpVar.b(), z5), new fdae() { // from class: yyt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        this.a.n(fdufVar, messageIdB, l, anhoVar, anhjVar, yji.b(ajltVar), false, z3);
                        return fctx.a;
                    }
                });
            }
            arrayList.add(dkyaVar);
            z4 = false;
            zaaVar = this;
            i2 = i5;
            context2 = context;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Integer c(anhj anhjVar, ajlt ajltVar) {
        int iG = fcva.G(f(ajltVar), anhjVar);
        if (iG == -1) {
            return null;
        }
        return Integer.valueOf(iG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006b, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(yyq yyqVar, fcxy fcxyVar) {
        yzi yziVar;
        angr angrVar;
        angr angrVar2;
        if (fcxyVar instanceof yzi) {
            yziVar = (yzi) fcxyVar;
            int i = yziVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yziVar.c = i - Integer.MIN_VALUE;
            } else {
                yziVar = new yzi(this, fcxyVar);
            }
        }
        Object objA = yziVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yziVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (this.j.a()) {
                fdpl fdplVar = this.d;
                yziVar.d = yyqVar;
                yziVar.c = 1;
                objA = fdtc.a(fdplVar, yziVar);
            } else {
                fdpl fdplVar2 = this.d;
                yziVar.d = yyqVar;
                yziVar.c = 2;
                objA = fdtc.a(fdplVar2, yziVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            yyqVar = yziVar.d;
            fctl.b(objA);
            aoer aoerVar = (aoer) objA;
            if (aoerVar == null || (angrVar = yyqVar.d) == null) {
                return null;
            }
            return angrVar.c(aoerVar);
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        yyqVar = yziVar.d;
        fctl.b(objA);
        aoer aoerVar2 = (aoer) objA;
        anhj anhjVarB = (aoerVar2 == null || (angrVar2 = yyqVar.d) == null) ? null : angrVar2.b(aoerVar2);
        if (anhjVarB == null) {
            return null;
        }
        return new anho(anhjVarB, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(adh adhVar, MessageId messageId, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        yzj yzjVar;
        dnvg dnvgVar;
        Uri uri;
        zaa zaaVar;
        Object obj;
        dnvg dnvgVar2;
        Object obj2;
        if (fcxyVar instanceof yzj) {
            yzjVar = (yzj) fcxyVar;
            int i = yzjVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                yzjVar.f = i - Integer.MIN_VALUE;
            } else {
                yzjVar = new yzj(this, fcxyVar);
            }
        }
        Object objB = yzjVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = yzjVar.f;
        if (i2 == 0) {
            fctl.b(objB);
            Intent intent = adhVar.b;
            dnvgVar = null;
            if (intent == null) {
                uri = null;
                if (uri == null) {
                    dnvi dnviVar = this.n;
                    obj = uri;
                    if (dnviVar != null) {
                        yzjVar.a = messageId;
                        yzjVar.b = fdaeVar;
                        yzjVar.c = uri;
                        yzjVar.f = 1;
                        objB = dnviVar.b(uri, yzjVar);
                        obj2 = uri;
                        if (objB == fcylVar) {
                            return fcylVar;
                        }
                    }
                    dnvgVar2 = dnvgVar;
                    MessageId messageId2 = messageId;
                    if (dnvgVar2 != null) {
                        Objects.toString(obj);
                        throw new IllegalStateException("Can't create sticker from ".concat(String.valueOf(obj)));
                    }
                    ckmc ckmcVar = ckmc.ADD_REACTION;
                    angp angpVarB = anhp.b(dnvgVar2);
                    ckmn ckmnVar = ckmn.EMOTIFY_CREATION;
                    fhaz fhazVarA = cqdr.a();
                    fhazVarA.getClass();
                    zaaVar = this;
                    zaaVar.o(ckmcVar, messageId2, angpVarB, ckmnVar, fhazVarA, null, false);
                    abvd abvdVar = zaaVar.r;
                    if (abvdVar != null) {
                        abvdVar.d(dnww.c);
                    }
                    fdaeVar.invoke();
                } else {
                    zaaVar = this;
                    abvd abvdVar2 = zaaVar.r;
                    if (abvdVar2 != null) {
                        abvdVar2.d(dnww.a);
                    }
                }
            } else {
                if (adhVar.a != -1) {
                    intent = null;
                }
                if (intent != null) {
                    uri = (Uri) intent.getParcelableExtra("resultKey");
                }
                if (uri == null) {
                }
            }
            dnwx dnwxVar = zaaVar.o;
            if (dnwxVar != null) {
                dnwxVar.a();
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj3 = yzjVar.c;
        Object obj4 = yzjVar.b;
        Object obj5 = yzjVar.a;
        fctl.b(objB);
        fdaeVar = obj4;
        messageId = obj5;
        obj2 = obj3;
        dnvgVar = (dnvg) objB;
        obj = obj2;
        dnvgVar2 = dnvgVar;
        MessageId messageId22 = messageId;
        if (dnvgVar2 != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List f(ajlt ajltVar) {
        return (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() && yji.b(ajltVar)) ? this.I : this.H;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(fduf fdufVar, boolean z, Long l) {
        if (z) {
            this.g.e(l);
        }
        fdufVar.f(true);
        this.J = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        this.p.f(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i(yyq yyqVar, boolean z, boolean z2, dktt dkttVar, fduf fdufVar, boolean z3) {
        String str = true != z3 ? "displayed on select" : "auto revealed";
        ajlt ajltVar = yyqVar.a;
        MessageId messageIdB = ajltVar.b();
        if (z) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleReactions");
            ekrd ekrdVar = (ekrd) ekrwVarE;
            ekrdVar.X(cqnc.c, messageIdB);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl", "shouldDisplay", 455, "ReactionsBarPopupUiAdapterImpl.kt")).t("Reaction bar not %s because it is in a dismissed state", str);
            return false;
        }
        if (dkttVar == null || (dkttVar instanceof aaam)) {
            if (z2) {
                return true;
            }
            ekrw ekrwVarE2 = a.e();
            ekrwVarE2.X(eksq.a, "BugleReactions");
            ekrd ekrdVar2 = (ekrd) ekrwVarE2;
            ekrdVar2.X(cqnc.c, messageIdB);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl", "shouldDisplay", 480, "ReactionsBarPopupUiAdapterImpl.kt")).t("Reaction bar not %s because reacting to the selected message is not allowed", str);
            return false;
        }
        if (!z3) {
            g(fdufVar, false, ajltVar.q());
            ekrw ekrwVarE3 = a.e();
            ekrwVarE3.X(eksq.a, "BugleReactions");
            ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl", "shouldDisplay", 466, "ReactionsBarPopupUiAdapterImpl.kt")).q("Reaction bar not displayed because another popup is open");
        }
        ekrw ekrwVarE4 = a.e();
        ekrwVarE4.X(eksq.a, "BugleReactions");
        ekrd ekrdVar3 = (ekrd) ekrwVarE4;
        ekrdVar3.X(cqnc.c, messageIdB);
        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/reactions/ReactionsBarPopupUiAdapterImpl", "shouldDisplay", 471, "ReactionsBarPopupUiAdapterImpl.kt")).t("Reaction bar not %s because another popup is open", str);
        return false;
    }
}
