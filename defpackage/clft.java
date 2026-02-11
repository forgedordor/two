package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clft implements bayk {
    public static final /* synthetic */ int a = 0;
    private static final eksp b = eksp.c("BugleReplies");
    private final clge c;
    private final dqsn d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clft(clge clgeVar, dqsn dqsnVar) {
        dqsnVar.getClass();
        this.c = clgeVar;
        this.d = dqsnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(MessageIdType messageIdType, MessageIdType messageIdType2) {
        String[] strArr = bqmc.a;
        bqkx bqkxVar = new bqkx();
        bqkxVar.d(messageIdType);
        bqkxVar.e(messageIdType2);
        bqkxVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bayk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        clfs clfsVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof clfs) {
            clfsVar = (clfs) fcxyVar;
            int i = clfsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                clfsVar.c = i - Integer.MIN_VALUE;
            } else {
                clfsVar = new clfs(this, fcxyVar);
            }
        }
        Object obj = clfsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = clfsVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = clfsVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarH = eiiy.h("RepliesOnOutgoingMessageInsertionListener::onBeforeInsertion");
        try {
            clge clgeVar = this.c;
            clfsVar.d = eieuVarH;
            clfsVar.c = 1;
            Object objA = fdin.a(eicg.a(clgeVar.a), new clgd(null, messageCoreData), clfsVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = objA;
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final /* synthetic */ void f(MessageCoreData messageCoreData, MessageIdType messageIdType) {
        bayj.a(messageCoreData, messageIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final void h(MessageCoreData messageCoreData) {
        clfy clfyVarW = messageCoreData.W();
        if (clfyVarW != null) {
            int iK = messageCoreData.k();
            final MessageIdType messageIdType = clfyVarW.b;
            if (iK != 3) {
                MessageIdType messageIdTypeC = messageCoreData.C();
                messageIdTypeC.getClass();
                c(messageIdTypeC, messageIdType);
            } else {
                final MessageIdType messageIdTypeC2 = messageCoreData.C();
                messageIdTypeC2.getClass();
                if (((Boolean) this.d.c("RepliesOnOutgoingMessageInsertionListener.onInsertInTransactionForDraft", new ejxr() { // from class: clfq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        brdr brdrVarD = MessagesTable.d();
                        brdrVarD.A("onInsertInTransactionForDraft");
                        final MessageIdType messageIdType2 = messageIdType;
                        brdrVarD.h(new Function() { // from class: clfr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                brec brecVar = (brec) obj;
                                int i = clft.a;
                                brecVar.p(messageIdType2);
                                return brecVar;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        boolean zU = brdrVarD.b().U();
                        if (zU) {
                            clft.c(messageIdTypeC2, messageIdType2);
                        }
                        return Boolean.valueOf(zU);
                    }
                })).booleanValue()) {
                    return;
                }
                b.n().q("RepliesOnOutgoingMessageInsertionListener skipped inserting draft reply to missing");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final boolean j() {
        return true;
    }

    @Override // defpackage.bayk
    public final /* synthetic */ void i(MessageCoreData messageCoreData) {
    }

    @Override // defpackage.bayk
    public final /* synthetic */ Object b(MessageCoreData messageCoreData, List list, fcxy fcxyVar) {
        return messageCoreData;
    }
}
