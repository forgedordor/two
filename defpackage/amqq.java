package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amqq implements cqto {
    final /* synthetic */ amqt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amqq(amqt amqtVar) {
        this.a = amqtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fJ() {
        final amqt amqtVar = this.a;
        amqtVar.f = cqty.b(amqtVar.c.a(amqt.e(), "EmergencySessionSupplier#suggestionsQueryRbm").f(new cqtk() { // from class: amql
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return amqtVar.d();
            }
        }, "EmergencySessionSupplier::register", "EmergencySessionSupplier::callback", "EmergencySessionSupplier::unregister"), amqtVar.e.a(new anpi() { // from class: amqo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.anpi
            public final eiju a() {
                return amqtVar.d();
            }
        }), amqtVar.d.f.a(new cqtk() { // from class: amqp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return amqtVar.d();
            }
        }, "EmergencySessionTimeoutTracker::Register", "EmergencySessionTimeoutTracker::Callback", "EmergencySessionTimeoutTracker::Unregister"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fK() {
        amqt amqtVar = this.a;
        cquc cqucVar = amqtVar.f;
        if (cqucVar != null) {
            cqucVar.a();
        }
        amqtVar.f = null;
    }
}
