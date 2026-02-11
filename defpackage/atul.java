package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atul extends fcyz implements fdat {
    int a;
    final /* synthetic */ atuo b;
    final /* synthetic */ atrj c;
    final /* synthetic */ audr d;
    final /* synthetic */ Uri e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atul(fcxy fcxyVar, atuo atuoVar, atrj atrjVar, audr audrVar, Uri uri) {
        super(2, fcxyVar);
        this.b = atuoVar;
        this.c = atrjVar;
        this.d = audrVar;
        this.e = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((atul) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ParticipantsTable.BindData bindData;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            atuo atuoVar = this.b;
            bakt baktVar = (bakt) atuoVar.a.b();
            atrj atrjVar = this.c;
            baktVar.P(atrjVar.f());
            audr audrVar = this.d;
            if (atrjVar.j().isEmpty() || atrjVar.a() == 4) {
                aufb aufbVar = audrVar.e;
                if (aufbVar == null) {
                    aufbVar = aufb.a;
                }
                aufa aufaVar = (aufa) aufb.a.createBuilder();
                aufaVar.getClass();
                if (!fdbq.f(aufbVar, aufc.a(aufaVar))) {
                    if (!audrVar.f) {
                        final byeb byebVar = (byeb) atuoVar.b.b();
                        final ConversationIdType conversationIdTypeF = atrjVar.f();
                        aufb aufbVar2 = audrVar.e;
                        if (aufbVar2 == null) {
                            aufbVar2 = aufb.a;
                        }
                        final aubq aubqVar = aufbVar2.c;
                        if (aubqVar == null) {
                            aubqVar = aubq.a;
                        }
                        aubqVar.getClass();
                        String str = aubqVar.d;
                        str.getClass();
                        if (str.length() == 0) {
                            bindData = null;
                        } else {
                            bsbo bsboVarE = ParticipantsTable.e();
                            bsboVarE.A("RcsGroupIconUpdater.getOriginatorParticipant");
                            bsboVarE.h(new Function() { // from class: atuk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo536andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Function
                                public final Object apply(Object obj2) {
                                    bsbx bsbxVar = (bsbx) obj2;
                                    bsbxVar.r(aubqVar.d);
                                    return bsbxVar;
                                }

                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            bsboVarE.d(new bsbl(ParticipantsTable.c.d, false));
                            bsboVarE.y(1);
                            bindData = (ParticipantsTable.BindData) bsboVarE.b().l();
                        }
                        final ParticipantsTable.BindData bindData2 = bindData;
                        SelfIdentityId selfIdentityIdB = atrjVar.b();
                        final axcy axcyVarE = atrjVar.e();
                        final int i2 = true != fdbq.f(this.e, Uri.EMPTY) ? 260 : 261;
                        eiju eijuVarH = ((aofc) byebVar.m.b()).e(selfIdentityIdB).h(new ejvr() { // from class: bydq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj2) {
                                final Optional optional = (Optional) obj2;
                                final ConversationIdType conversationIdType = conversationIdTypeF;
                                final axcy axcyVar = axcyVarE;
                                final ParticipantsTable.BindData bindData3 = bindData2;
                                final byeb byebVar2 = byebVar;
                                final int i3 = i2;
                                byebVar2.j.d("TombstoneInserter#insertRcsGroupIconTombstone", new Runnable() { // from class: bydr
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ekgb ekgbVarR;
                                        axcy axcyVar2 = axcyVar;
                                        ParticipantsTable.BindData bindData4 = bindData3;
                                        ParticipantsTable.BindData bindDataA = bindData4 != null ? bindData4 : axcyVar2.a();
                                        if (bindData4 != null) {
                                            ekgbVarR = ekgb.r(bindData4);
                                        } else {
                                            int i4 = ekgb.d;
                                            ekgbVarR = ekoe.a;
                                        }
                                        ekgb ekgbVar = ekgbVarR;
                                        int i5 = i3;
                                        ConversationIdType conversationIdType2 = conversationIdType;
                                        Optional optional2 = optional;
                                        byeb byebVar3 = byebVar2;
                                        byebVar3.l(optional2, conversationIdType2, axcyVar2, bindDataA, ekgbVar, i5, byebVar3.f.f().toEpochMilli(), -1L, null);
                                    }
                                });
                                return null;
                            }
                        }, byebVar.n);
                        this.a = 1;
                        if (fdxs.c(eijuVarH, this) == fcylVar) {
                            return fcylVar;
                        }
                    }
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        atul atulVar = new atul(fcxyVar, this.b, this.c, this.d, this.e);
        atulVar.f = obj;
        return atulVar;
    }
}
