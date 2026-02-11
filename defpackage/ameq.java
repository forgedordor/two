package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.message.internal.CoreBugleMessageId;
import com.google.android.apps.messaging.shared.api.messaging.message.internal.CoreBuglePartialMessageId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.MessageData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.PartsTable;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.DesugarArrays;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ameq implements anbi {
    public final alxs a;
    public final fcsu b;
    public final Context c;
    public final fcsu d;
    private final amtw e;
    private final ekgp f;
    private final boolean g;
    private final alxh h;
    private final Optional i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ameq(Context context, alxs alxsVar, fcsu fcsuVar, amtw amtwVar, ekgp ekgpVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, boolean z, alxh alxhVar, Optional optional) {
        this.c = context;
        this.a = alxsVar;
        this.b = fcsuVar;
        this.e = amtwVar;
        this.f = ekgpVar;
        this.j = fcsuVar2;
        this.k = fcsuVar3;
        this.d = fcsuVar4;
        this.l = fcsuVar5;
        this.g = z;
        this.h = alxhVar;
        this.i = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v60, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r5v13, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c0 A[PHI: r20
      0x01c0: PHI (r20v4 alxs) = (r20v3 alxs), (r20v7 alxs) binds: [B:51:0x01be, B:48:0x01b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c2 A[PHI: r20
      0x01c2: PHI (r20v6 alxs) = (r20v3 alxs), (r20v7 alxs) binds: [B:51:0x01be, B:48:0x01b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x027d A[SYNTHETIC] */
    @Override // defpackage.anbi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekgb a(MessagesTable.BindData bindData, ekgb ekgbVar, ConversationId conversationId, andw andwVar, final ekgp ekgpVar, ancl anclVar, final ajts ajtsVar) {
        MessageId coreBugleMessageId;
        ekfw ekfwVar;
        anlb anlbVarA;
        final MessagesTable.BindData bindData2;
        final andw andwVar2;
        anpj anpkVar;
        anpj anpjVar;
        alxs alxsVar;
        ajmc ajmcVarE;
        ResolvedRecipient resolvedRecipientC;
        ajmc alwoVar;
        int i;
        boolean z;
        final ameq ameqVar = this;
        MessagesTable.BindData bindData3 = bindData;
        ekgb ekgbVar2 = ekgbVar;
        ancl anclVar2 = anclVar;
        boolean z2 = ameqVar.g;
        ekgb ekgbVarB = z2 ? ameqVar.e.b(bindData3, ekgbVar2, anclVar2) : ekgb.r(ameqVar.e.a(bindData3, ekgbVar2, anclVar2));
        int i2 = ekgb.d;
        ekfw ekfwVar2 = new ekfw();
        int i3 = 0;
        while (true) {
            int i4 = ((ekoe) ekgbVarB).c;
            if (i3 >= i4) {
                return ekfwVar2.g();
            }
            if (!z2 || ekgbVar2.isEmpty()) {
                coreBugleMessageId = new CoreBugleMessageId(bindData3.E(), -1L);
            } else {
                coreBugleMessageId = ekgbVar2.size() > 1 ? new CoreBuglePartialMessageId(bindData3.E(), Long.parseLong(((PartsTable.BindData) ekgbVar2.get(i3)).K())) : new CoreBugleMessageId(bindData3.E(), Long.parseLong(((PartsTable.BindData) ekgbVar2.get(i3)).K()), bindData3.I(), ((Boolean) ameqVar.k.b()).booleanValue() ? bindData3.H() : basd.a);
            }
            ekgp ekgpVar2 = ameqVar.f;
            anmk anmkVar = (anmk) ekgpVar2.get(Integer.valueOf(bindData3.s()));
            if (anmkVar != null) {
                ekfwVar = ekfwVar2;
                anlbVarA = anmkVar.a(ameqVar.c.getResources(), bindData3, ekgbVar2, andwVar, anclVar2, ajtsVar);
            } else {
                ekfwVar = ekfwVar2;
                anlbVarA = null;
            }
            anmk anmkVar2 = (anmk) ekgpVar2.get(Integer.valueOf(bindData.s()));
            if (anmkVar2 != null) {
                bindData2 = bindData;
                anpkVar = anmkVar2.b(ameqVar.c.getResources(), bindData2, ekgbVar, andwVar, anclVar, ajtsVar);
                andwVar2 = andwVar;
            } else {
                bindData2 = bindData;
                andwVar2 = andwVar;
                anpkVar = new anpk(null);
            }
            alxs alxsVar2 = ameqVar.a;
            aoer aoerVar = (aoer) ekgpVar.get(bindData2.Z());
            if (MessageData.cT(bindData2.s())) {
                final ajlq ajlqVarA = anea.a(bindData2.s());
                cczi ccziVar = ames.e;
                if (((Boolean) ccziVar.e()).booleanValue()) {
                    Optional optional = ameqVar.i;
                    if (optional.isEmpty()) {
                        anpjVar = anpkVar;
                    } else {
                        anpjVar = anpkVar;
                        ajlq ajlqVarA2 = ((amhc) optional.get()).a(bindData2.E(), bindData2.I());
                        if (ajlqVarA2 != null && ajlqVarA.a(ajlqVarA2)) {
                            ajlqVarA = ajlqVarA2;
                        }
                    }
                    ekgb ekgbVar3 = ((anar) anclVar).i;
                    if (ajtsVar == null || !bvdi.d(ajtsVar.A())) {
                        alxsVar = alxsVar2;
                        z = andwVar2.a() == ekgbVar3.size();
                    } else {
                        ekgb ekgbVarD = andwVar2.d();
                        alxsVar = alxsVar2;
                        final ekhx ekhxVar = (ekhx) Collection.EL.stream(ekgpVar.values()).map(new Function() { // from class: aokr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return ((aoer) obj).o();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).filter(new Predicate() { // from class: aoks
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            /* renamed from: negate */
                            public final /* synthetic */ Predicate mo538negate() {
                                return Predicate$CC.$default$negate(this);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return ((Optional) obj).isPresent();
                            }
                        }).map(new Function() { // from class: aokt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return (alqm) ((Optional) obj).get();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).collect(ekcv.b);
                        if (((ekgb) Collection.EL.stream(ekgbVarD).filter(new Predicate() { // from class: aoku
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            /* renamed from: negate */
                            public final /* synthetic */ Predicate mo538negate() {
                                return Predicate$CC.$default$negate(this);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return !ekhxVar.contains(((Recipient) obj).g());
                            }
                        }).collect(ekcv.a)).size() == ekgbVar3.size()) {
                        }
                    }
                    alwq alwqVar = new alwq(z, ekgbVar3);
                    if (aoerVar == null) {
                        ajmcVarE = new amel(ajlqVarA, alwqVar, bindData2.z());
                    } else if (((Boolean) ccziVar.e()).booleanValue()) {
                        Optional optional2 = ameqVar.i;
                        ajmcVarE = ((Boolean) optional2.map(new Function() { // from class: amep
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                ajlq ajlqVar = ajlqVarA;
                                int iM = bindData2.m();
                                ajlqVar.getClass();
                                boolean z3 = false;
                                if (iM == 0 || iM == 1 ? ajlqVar == ajlq.SENDING : !(iM != 3 || ajlqVar.b())) {
                                    z3 = true;
                                }
                                return Boolean.valueOf(z3);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).orElse(false)).booleanValue() ? ((amhc) optional2.get()).e(bindData2.E(), bindData2.I(), aoerVar, ajlqVarA, alwqVar, bindData2.z()) : ameh.g(aoerVar, ajlqVarA, alwqVar, bindData2.z());
                    }
                }
                amvr amvrVar = (amvr) ekgbVarB.get(i3);
                i = 0;
                while (true) {
                    if (i >= i4) {
                        i = 0;
                        break;
                    }
                    if (ekgbVarB.get(i) instanceof amwf) {
                        break;
                    }
                    i++;
                }
                boolean z3 = i != i3;
                ekgb ekgbVarD2 = andwVar2.d();
                fcsu fcsuVar = new fcsu() { // from class: ameo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fcsu
                    public final Object b() {
                        ameq ameqVar2 = this.a;
                        return Optional.of(new angf((fdjx) ((ahlx) ameqVar2.d.b()).a.a.a.oS.b(), ameqVar2, andwVar2, ekgpVar, ajtsVar));
                    }
                };
                ekfw ekfwVar3 = ekfwVar;
                ekfwVar3.h(alxsVar.a(coreBugleMessageId, conversationId, ajtsVar, bindData2, alwoVar, amvrVar, anclVar, anlbVarA, anpjVar, z3, ekgbVarD2, fcsuVar));
                i3++;
                bindData3 = bindData;
                ekgbVar2 = ekgbVar;
                anclVar2 = anclVar;
                ekfwVar2 = ekfwVar3;
                ekgbVarB = ekgbVarB;
                ameqVar = this;
            } else {
                anpjVar = anpkVar;
                alxsVar = alxsVar2;
                ejwl.m(MessageData.cJ(bindData2.s()), "unknown status, expected incoming");
                String strAa = bindData2.aa();
                if (strAa == null || aoerVar == null || (resolvedRecipientC = andwVar2.c(strAa)) == null) {
                    ajmcVarE = amek.a;
                } else {
                    alwoVar = new alwo(resolvedRecipientC, aoerVar);
                    amvr amvrVar2 = (amvr) ekgbVarB.get(i3);
                    i = 0;
                    while (true) {
                        if (i >= i4) {
                        }
                        i++;
                    }
                    if (i != i3) {
                    }
                    ekgb ekgbVarD22 = andwVar2.d();
                    fcsu fcsuVar2 = new fcsu() { // from class: ameo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fcsu
                        public final Object b() {
                            ameq ameqVar2 = this.a;
                            return Optional.of(new angf((fdjx) ((ahlx) ameqVar2.d.b()).a.a.a.oS.b(), ameqVar2, andwVar2, ekgpVar, ajtsVar));
                        }
                    };
                    ekfw ekfwVar32 = ekfwVar;
                    ekfwVar32.h(alxsVar.a(coreBugleMessageId, conversationId, ajtsVar, bindData2, alwoVar, amvrVar2, anclVar, anlbVarA, anpjVar, z3, ekgbVarD22, fcsuVar2));
                    i3++;
                    bindData3 = bindData;
                    ekgbVar2 = ekgbVar;
                    anclVar2 = anclVar;
                    ekfwVar2 = ekfwVar32;
                    ekgbVarB = ekgbVarB;
                    ameqVar = this;
                }
            }
            alwoVar = ajmcVarE;
            amvr amvrVar22 = (amvr) ekgbVarB.get(i3);
            i = 0;
            while (true) {
                if (i >= i4) {
                }
                i++;
            }
            if (i != i3) {
            }
            ekgb ekgbVarD222 = andwVar2.d();
            fcsu fcsuVar22 = new fcsu() { // from class: ameo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fcsu
                public final Object b() {
                    ameq ameqVar2 = this.a;
                    return Optional.of(new angf((fdjx) ((ahlx) ameqVar2.d.b()).a.a.a.oS.b(), ameqVar2, andwVar2, ekgpVar, ajtsVar));
                }
            };
            ekfw ekfwVar322 = ekfwVar;
            ekfwVar322.h(alxsVar.a(coreBugleMessageId, conversationId, ajtsVar, bindData2, alwoVar, amvrVar22, anclVar, anlbVarA, anpjVar, z3, ekgbVarD222, fcsuVar22));
            i3++;
            bindData3 = bindData;
            ekgbVar2 = ekgbVar;
            anclVar2 = anclVar;
            ekfwVar2 = ekfwVar322;
            ekgbVarB = ekgbVarB;
            ameqVar = this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgb b(PartsTable.BindData[] bindDataArr, boolean z) {
        if (!this.g || bindDataArr.length < 2) {
            return ekgb.p(bindDataArr);
        }
        Comparator comparatorComparingInt = Comparator.CC.comparingInt(new ToIntFunction() { // from class: amem
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return Integer.parseInt(((PartsTable.BindData) obj).K());
            }
        });
        if (!z) {
            comparatorComparingInt = Comparator.EL.reversed(comparatorComparingInt);
        }
        Stream streamSorted = DesugarArrays.stream(bindDataArr).sorted(comparatorComparingInt);
        int i = ekgb.d;
        return (ekgb) streamSorted.collect(ekcv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ajlt c(MessagesTable.BindData bindData, ConversationId conversationId, int i, ajts ajtsVar) {
        CoreBugleMessageId coreBugleMessageId = new CoreBugleMessageId(bindData.E(), -1L);
        amej amejVar = amej.a;
        amtn amtnVar = new amtn(i);
        ancl anclVar = ancl.n;
        anpk anpkVar = new anpk(null);
        int i2 = ekgb.d;
        return this.a.a(coreBugleMessageId, conversationId, ajtsVar, bindData, amejVar, amtnVar, anclVar, null, anpkVar, false, ekoe.a, new amen());
    }
}
