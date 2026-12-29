package com.example.domain.otp;

import androidx.autofill.HintConstants;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: OtpExtractor.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001:\u00039:;B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tJ\u000e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tJ\u0010\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\tH\u0002J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002J:\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0$2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0$J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00052\u0006\u0010\u001e\u001a\u00020\tH\u0002J&\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0\u0005H\u0002J,\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00052\u0006\u00100\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020'0\u0005H\u0002J0\u00101\u001a\u0002022\u0006\u00103\u001a\u00020/2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020)2\u0006\u00106\u001a\u00020)H\u0002J\u001a\u00107\u001a\u0004\u0018\u00010\t2\u0006\u00108\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0004\u0012\u00020\t0\r0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b=\u0012\b\b>\u0012\u0004\b\u0003\u0010\u0002¨\u0006<"}, d2 = {"Lcom/example/domain/otp/OtpExtractor;", "", "<init>", "()V", "strongOtpKeywords", "", "Lcom/example/domain/otp/OtpExtractor$KeywordRule;", "mediumOtpKeywords", "amountKeywords", "", "cardKeywords", "trackingKeywords", "serviceMatchers", "Lkotlin/Pair;", "dateRegex", "Lkotlin/text/Regex;", "timeRegex", "iranianPhoneRegex", "landlineRegex", "maskedCardRegex", "fullCardRegex", "formattedAmountRegex", "googleOtpRegex", "hyphenatedOtpRegex", "plainDigitOtpRegex", "normalizeDigits", "input", "toPersianDigits", "normalizePersianText", "stripTrackingKeywordsForOtpScan", "normText", "extract", "Lcom/example/domain/otp/OtpExtractionResult;", "message", "sender", "ignoredSenders", "", "ignoredKeywords", "collectExcludedSpans", "Lkotlin/ranges/IntRange;", "overlapsExcluded", "", "start", "", "endExclusive", "excludedSpans", "collectCandidates", "Lcom/example/domain/otp/OtpExtractor$Candidate;", "originalText", "scoreCandidate", "Lcom/example/domain/otp/OtpExtractor$CandidateEvaluation;", "candidate", "otpKeywordScanText", "hasAnyStrongOtpKeyword", "hasAnyMediumOtpKeyword", "detectService", "normSender", "Candidate", "KeywordRule", "CandidateEvaluation", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
/* loaded from: classes5.dex */
public final class OtpExtractor {
    public static final int $stable = 0;
    public static final OtpExtractor INSTANCE = new OtpExtractor();
    private static final List<KeywordRule> strongOtpKeywords = CollectionsKt.listOf((Object[]) new KeywordRule[]{new KeywordRule("رمز یک\u200cبارمصرف", 60, "رمز یک\u200cبارمصرف", true), new KeywordRule("رمز یکبار مصرف", 60, "رمز یک\u200cبارمصرف", true), new KeywordRule("رمز یک بار مصرف", 60, "رمز یک\u200cبارمصرف", true), new KeywordRule("رمز پویا", 60, "رمز پویا", true), new KeywordRule("رمز دوم پویا", 62, "رمز پویا", true), new KeywordRule("رمز دوم", 58, "رمز دوم", true), new KeywordRule("رمز عبور یکبار", 58, "رمز یک\u200cبارمصرف", true), new KeywordRule("گذرواژه یکبار", 58, "رمز یک\u200cبارمصرف", true), new KeywordRule("کد تایید", 58, "کد تایید", true), new KeywordRule("کد تأیید", 58, "کد تایید", true), new KeywordRule("کد ورود", 56, "کد ورود", true), new KeywordRule("کد فعالسازی", 56, "کد فعال\u200cسازی", true), new KeywordRule("کد فعال\u200cسازی", 56, "کد فعال\u200cسازی", true), new KeywordRule("کد احراز هویت", 58, "کد احراز هویت", true), new KeywordRule("کد امنیتی", 56, "کد امنیتی", true), new KeywordRule("کد ثبت نام", 54, "کد ثبت\u200cنام", true), new KeywordRule("کد ثبت\u200cنام", 54, "کد ثبت\u200cنام", true), new KeywordRule("کد بازیابی", 54, "کد بازیابی", true), new KeywordRule("کد تغییر رمز", 54, "کد امنیتی", true), new KeywordRule("verification code", 58, "کد تایید", true), new KeywordRule("verify code", 56, "کد تایید", true), new KeywordRule("confirmation code", 56, "کد تایید", true), new KeywordRule("authentication code", 58, "کد احراز هویت", true), new KeywordRule("security code", 56, "کد امنیتی", true), new KeywordRule("login code", 56, "کد ورود", true), new KeywordRule("one-time password", 58, "رمز یک\u200cبارمصرف", true), new KeywordRule("one time password", 58, "رمز یک\u200cبارمصرف", true), new KeywordRule("passcode", 54, "رمز عبور", true), new KeywordRule("otp", 56, "کد یک\u200cبارمصرف", true), new KeywordRule("2fa", 54, "کد دوعاملی", true), new KeywordRule("two-factor", 54, "کد دوعاملی", true)});
    private static final List<KeywordRule> mediumOtpKeywords = CollectionsKt.listOf((Object[]) new KeywordRule[]{new KeywordRule("رمز:", 46, "رمز پویا", false), new KeywordRule("رمز :", 46, "رمز پویا", false), new KeywordRule("کد:", 46, "کد تایید", false), new KeywordRule("کد :", 46, "کد تایید", false), new KeywordRule("پویا", 42, "رمز پویا", false), new KeywordRule("تایید", 36, "کد تایید", false), new KeywordRule("تأیید", 36, "کد تایید", false), new KeywordRule("احراز هویت", 40, "کد احراز هویت", false), new KeywordRule("فعالسازی", 36, "کد فعال\u200cسازی", false), new KeywordRule("فعال\u200cسازی", 36, "کد فعال\u200cسازی", false), new KeywordRule("ورود", 34, "کد ورود", false), new KeywordRule("رمز", 34, "رمز", false), new KeywordRule("کد", 30, "کد تایید", false), new KeywordRule("code", 38, "کد تایید", false), new KeywordRule("verify", 36, "کد تایید", false), new KeywordRule("verification", 38, "کد تایید", false), new KeywordRule("pin", 36, "پین کد", false), new KeywordRule(HintConstants.AUTOFILL_HINT_PASSWORD, 36, "رمز عبور", false), new KeywordRule("login", 34, "کد ورود", false), new KeywordRule("auth", 34, "کد احراز هویت", false)});
    private static final List<String> amountKeywords = CollectionsKt.listOf((Object[]) new String[]{"ریال", "تومان", "تومن", "مبلغ", "مانده", "موجودی", "کارمزد", "برداشت", "واریز", "بدهکار", "بستانکار", "irr", "rial", "toman"});
    private static final List<String> cardKeywords = CollectionsKt.listOf((Object[]) new String[]{"کارت", "شماره کارت", "شبا", "حساب", "سپرده", "cvv", "cvv2", "انقضا", "card", "acct", "account", "iban"});
    private static final List<String> trackingKeywords = CollectionsKt.listOf((Object[]) new String[]{"کد پیگیری", "شماره پیگیری", "کد رهگیری", "شماره رهگیری", "شماره مرجع", "کد مرجع", "شماره تراکنش", "شناسه پرداخت", "شناسه قبض", "شماره سفارش", "کد سفارش", "شماره فاکتور", "کد اشتراک", "tracking", "reference", "ref", "order", "receipt", "txid"});
    private static final List<Pair<List<String>, String>> serviceMatchers = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"blubank", "blu", "بلوبانک", "بلو بانک", "بانک سامان"}), "بلوبانک"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"mellat", "بانک ملت", "به پرداخت", "بهپرداخت"}), "بانک ملت"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"melli", "بانک ملی", "بام"}), "بانک ملی"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"saman", "سامان"}), "بانک سامان"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"pasargad", "پاسارگاد", "ویپاد", "wepod"}), "بانک پاسارگاد"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"tejarat", "تجارت"}), "بانک تجارت"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"refah", "رفاه"}), "بانک رفاه"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"sepah", "سپه", "امیدبانک"}), "بانک سپه"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"resalat", "رسالت"}), "بانک رسالت"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"shahr", "بانک شهر"}), "بانک شهر"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"ayandeh", "آینده", "آب\u200cانک", "ابانک"}), "بانک آینده"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"keshavarzi", "کشاورزی"}), "بانک کشاورزی"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"shaparak", "شاپرک"}), "شاپرک"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"snapp", "اسنپ"}), "اسنپ"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"tapsi", "تپسی"}), "تپسی"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"digikala", "دیجی\u200cکالا", "دیجی کالا", "دیجیکالا"}), "دیجی\u200cکالا"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"divar", "دیوار"}), "دیوار"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"rubika", "روبیکا"}), "روبیکا"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"bale", "پیام رسان بله", "پیام\u200cرسان بله", "بله"}), "بله"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"eitaa", "ایتا"}), "ایتا"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"telegram", "تلگرام"}), "تلگرام"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"google", "گوگل", "g-"}), "گوگل"), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"asanpardakht", "آسان پرداخت", "آپ"}), "آپ")});
    private static final Regex dateRegex = new Regex("(?<!\\d)(?:\\d{4}[/-](?:0?[1-9]|1[0-2])[/-](?:0?[1-9]|[12]\\d|3[01])|(?:0?[1-9]|[12]\\d|3[01])[/-](?:0?[1-9]|1[0-2])[/-]\\d{2,4})(?!\\d)");
    private static final Regex timeRegex = new Regex("\\b\\d{1,2}:\\d{2}(:\\d{2})?\\b");
    private static final Regex iranianPhoneRegex = new Regex("(?<!\\d)(?:\\+?98|0098|0)?9\\d{9}(?!\\d)");
    private static final Regex landlineRegex = new Regex("(?<!\\d)0\\d{2,3}-?\\d{7,8}(?!\\d)");
    private static final Regex maskedCardRegex = new Regex("\\d{4}[*•xX\\-_\\s]{2,12}\\d{4}");
    private static final Regex fullCardRegex = new Regex("(?<!\\d)\\d{4}[-\\s]?\\d{4}[-\\s]?\\d{4}[-\\s]?\\d{4}(?!\\d)");
    private static final Regex formattedAmountRegex = new Regex("(?<!\\d)\\d{1,3}(?:[,،.]\\d{3})+(?!\\d)");
    private static final Regex googleOtpRegex = new Regex("\\b[Gg]-(\\d{4,8})\\b");
    private static final Regex hyphenatedOtpRegex = new Regex("(?<![0-9A-Za-z_/+*-])(?<!\\d\\.)(\\d{2,4}-\\d{2,4}(?:-\\d{2,4})?)(?!(?:\\.\\d|[0-9_/*-]))");
    private static final Regex plainDigitOtpRegex = new Regex("(?<![0-9A-Za-z_/+*-])(?<!\\d\\.)(\\d{4,8})(?!(?:\\.\\d|[0-9_/*-]))");

    /* compiled from: OtpExtractor.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0006HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lcom/example/domain/otp/OtpExtractor$Candidate;", "", "start", "", "endExclusive", "rawToken", "", "cleanDigits", "originalDigits", "isHyphenated", "", "hasGooglePrefix", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getStart", "()I", "getEndExclusive", "getRawToken", "()Ljava/lang/String;", "getCleanDigits", "getOriginalDigits", "()Z", "getHasGooglePrefix", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private static final /* data */ class Candidate {
        private final String cleanDigits;
        private final int endExclusive;
        private final boolean hasGooglePrefix;
        private final boolean isHyphenated;
        private final String originalDigits;
        private final String rawToken;
        private final int start;

        public Candidate(int i, int i2, String rawToken, String cleanDigits, String originalDigits, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(rawToken, "rawToken");
            Intrinsics.checkNotNullParameter(cleanDigits, "cleanDigits");
            Intrinsics.checkNotNullParameter(originalDigits, "originalDigits");
            this.start = i;
            this.endExclusive = i2;
            this.rawToken = rawToken;
            this.cleanDigits = cleanDigits;
            this.originalDigits = originalDigits;
            this.isHyphenated = z;
            this.hasGooglePrefix = z2;
        }

        public static /* synthetic */ Candidate copy$default(Candidate candidate, int i, int i2, String str, String str2, String str3, boolean z, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = candidate.start;
            }
            if ((i3 & 2) != 0) {
                i2 = candidate.endExclusive;
            }
            if ((i3 & 4) != 0) {
                str = candidate.rawToken;
            }
            if ((i3 & 8) != 0) {
                str2 = candidate.cleanDigits;
            }
            if ((i3 & 16) != 0) {
                str3 = candidate.originalDigits;
            }
            if ((i3 & 32) != 0) {
                z = candidate.isHyphenated;
            }
            if ((i3 & 64) != 0) {
                z2 = candidate.hasGooglePrefix;
            }
            boolean z3 = z;
            boolean z4 = z2;
            String str4 = str3;
            String str5 = str;
            return candidate.copy(i, i2, str5, str2, str4, z3, z4);
        }

        /* renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* renamed from: component2, reason: from getter */
        public final int getEndExclusive() {
            return this.endExclusive;
        }

        /* renamed from: component3, reason: from getter */
        public final String getRawToken() {
            return this.rawToken;
        }

        /* renamed from: component4, reason: from getter */
        public final String getCleanDigits() {
            return this.cleanDigits;
        }

        /* renamed from: component5, reason: from getter */
        public final String getOriginalDigits() {
            return this.originalDigits;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getIsHyphenated() {
            return this.isHyphenated;
        }

        /* renamed from: component7, reason: from getter */
        public final boolean getHasGooglePrefix() {
            return this.hasGooglePrefix;
        }

        public final Candidate copy(int start, int endExclusive, String rawToken, String cleanDigits, String originalDigits, boolean isHyphenated, boolean hasGooglePrefix) {
            Intrinsics.checkNotNullParameter(rawToken, "rawToken");
            Intrinsics.checkNotNullParameter(cleanDigits, "cleanDigits");
            Intrinsics.checkNotNullParameter(originalDigits, "originalDigits");
            return new Candidate(start, endExclusive, rawToken, cleanDigits, originalDigits, isHyphenated, hasGooglePrefix);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Candidate)) {
                return false;
            }
            Candidate candidate = (Candidate) other;
            return this.start == candidate.start && this.endExclusive == candidate.endExclusive && Intrinsics.areEqual(this.rawToken, candidate.rawToken) && Intrinsics.areEqual(this.cleanDigits, candidate.cleanDigits) && Intrinsics.areEqual(this.originalDigits, candidate.originalDigits) && this.isHyphenated == candidate.isHyphenated && this.hasGooglePrefix == candidate.hasGooglePrefix;
        }

        public final String getCleanDigits() {
            return this.cleanDigits;
        }

        public final int getEndExclusive() {
            return this.endExclusive;
        }

        public final boolean getHasGooglePrefix() {
            return this.hasGooglePrefix;
        }

        public final String getOriginalDigits() {
            return this.originalDigits;
        }

        public final String getRawToken() {
            return this.rawToken;
        }

        public final int getStart() {
            return this.start;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.start) * 31) + Integer.hashCode(this.endExclusive)) * 31) + this.rawToken.hashCode()) * 31) + this.cleanDigits.hashCode()) * 31) + this.originalDigits.hashCode()) * 31) + Boolean.hashCode(this.isHyphenated)) * 31) + Boolean.hashCode(this.hasGooglePrefix);
        }

        public final boolean isHyphenated() {
            return this.isHyphenated;
        }

        public String toString() {
            return "Candidate(start=" + this.start + ", endExclusive=" + this.endExclusive + ", rawToken=" + this.rawToken + ", cleanDigits=" + this.cleanDigits + ", originalDigits=" + this.originalDigits + ", isHyphenated=" + this.isHyphenated + ", hasGooglePrefix=" + this.hasGooglePrefix + ")";
        }
    }

    /* compiled from: OtpExtractor.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/example/domain/otp/OtpExtractor$CandidateEvaluation;", "", "score", "", "categoryLabel", "", "matchedKeyword", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getScore", "()I", "getCategoryLabel", "()Ljava/lang/String;", "getMatchedKeyword", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private static final /* data */ class CandidateEvaluation {
        private final String categoryLabel;
        private final String matchedKeyword;
        private final int score;

        public CandidateEvaluation(int i, String categoryLabel, String str) {
            Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
            this.score = i;
            this.categoryLabel = categoryLabel;
            this.matchedKeyword = str;
        }

        public static /* synthetic */ CandidateEvaluation copy$default(CandidateEvaluation candidateEvaluation, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = candidateEvaluation.score;
            }
            if ((i2 & 2) != 0) {
                str = candidateEvaluation.categoryLabel;
            }
            if ((i2 & 4) != 0) {
                str2 = candidateEvaluation.matchedKeyword;
            }
            return candidateEvaluation.copy(i, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getScore() {
            return this.score;
        }

        /* renamed from: component2, reason: from getter */
        public final String getCategoryLabel() {
            return this.categoryLabel;
        }

        /* renamed from: component3, reason: from getter */
        public final String getMatchedKeyword() {
            return this.matchedKeyword;
        }

        public final CandidateEvaluation copy(int score, String categoryLabel, String matchedKeyword) {
            Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
            return new CandidateEvaluation(score, categoryLabel, matchedKeyword);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CandidateEvaluation)) {
                return false;
            }
            CandidateEvaluation candidateEvaluation = (CandidateEvaluation) other;
            return this.score == candidateEvaluation.score && Intrinsics.areEqual(this.categoryLabel, candidateEvaluation.categoryLabel) && Intrinsics.areEqual(this.matchedKeyword, candidateEvaluation.matchedKeyword);
        }

        public final String getCategoryLabel() {
            return this.categoryLabel;
        }

        public final String getMatchedKeyword() {
            return this.matchedKeyword;
        }

        public final int getScore() {
            return this.score;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.score) * 31) + this.categoryLabel.hashCode()) * 31) + (this.matchedKeyword == null ? 0 : this.matchedKeyword.hashCode());
        }

        public String toString() {
            return "CandidateEvaluation(score=" + this.score + ", categoryLabel=" + this.categoryLabel + ", matchedKeyword=" + this.matchedKeyword + ")";
        }
    }

    /* compiled from: OtpExtractor.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/example/domain/otp/OtpExtractor$KeywordRule;", "", "term", "", "weight", "", "categoryLabel", "isStrong", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Z)V", "getTerm", "()Ljava/lang/String;", "getWeight", "()I", "getCategoryLabel", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    private static final /* data */ class KeywordRule {
        private final String categoryLabel;
        private final boolean isStrong;
        private final String term;
        private final int weight;

        public KeywordRule(String term, int i, String categoryLabel, boolean z) {
            Intrinsics.checkNotNullParameter(term, "term");
            Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
            this.term = term;
            this.weight = i;
            this.categoryLabel = categoryLabel;
            this.isStrong = z;
        }

        public static /* synthetic */ KeywordRule copy$default(KeywordRule keywordRule, String str, int i, String str2, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = keywordRule.term;
            }
            if ((i2 & 2) != 0) {
                i = keywordRule.weight;
            }
            if ((i2 & 4) != 0) {
                str2 = keywordRule.categoryLabel;
            }
            if ((i2 & 8) != 0) {
                z = keywordRule.isStrong;
            }
            return keywordRule.copy(str, i, str2, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTerm() {
            return this.term;
        }

        /* renamed from: component2, reason: from getter */
        public final int getWeight() {
            return this.weight;
        }

        /* renamed from: component3, reason: from getter */
        public final String getCategoryLabel() {
            return this.categoryLabel;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getIsStrong() {
            return this.isStrong;
        }

        public final KeywordRule copy(String term, int weight, String categoryLabel, boolean isStrong) {
            Intrinsics.checkNotNullParameter(term, "term");
            Intrinsics.checkNotNullParameter(categoryLabel, "categoryLabel");
            return new KeywordRule(term, weight, categoryLabel, isStrong);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeywordRule)) {
                return false;
            }
            KeywordRule keywordRule = (KeywordRule) other;
            return Intrinsics.areEqual(this.term, keywordRule.term) && this.weight == keywordRule.weight && Intrinsics.areEqual(this.categoryLabel, keywordRule.categoryLabel) && this.isStrong == keywordRule.isStrong;
        }

        public final String getCategoryLabel() {
            return this.categoryLabel;
        }

        public final String getTerm() {
            return this.term;
        }

        public final int getWeight() {
            return this.weight;
        }

        public int hashCode() {
            return (((((this.term.hashCode() * 31) + Integer.hashCode(this.weight)) * 31) + this.categoryLabel.hashCode()) * 31) + Boolean.hashCode(this.isStrong);
        }

        public final boolean isStrong() {
            return this.isStrong;
        }

        public String toString() {
            return "KeywordRule(term=" + this.term + ", weight=" + this.weight + ", categoryLabel=" + this.categoryLabel + ", isStrong=" + this.isStrong + ")";
        }
    }

    private OtpExtractor() {
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x011a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011d A[LOOP:2: B:25:0x00f0->B:36:0x011d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021b A[LOOP:4: B:63:0x01f0->B:74:0x021b, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.example.domain.otp.OtpExtractor.Candidate> collectCandidates(java.lang.String r35, java.lang.String r36, java.util.List<kotlin.ranges.IntRange> r37) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.domain.otp.OtpExtractor.collectCandidates(java.lang.String, java.lang.String, java.util.List):java.util.List");
    }

    private final List<IntRange> collectExcludedSpans(String normText) {
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.listOf((Object[]) new Regex[]{dateRegex, timeRegex, iranianPhoneRegex, landlineRegex, maskedCardRegex, fullCardRegex, formattedAmountRegex}).iterator();
        while (it.hasNext()) {
            Iterator it2 = Regex.findAll$default((Regex) it.next(), normText, 0, 2, null).iterator();
            while (it2.hasNext()) {
                arrayList.add(((MatchResult) it2.next()).getRange());
            }
        }
        return arrayList;
    }

    private final String detectService(String normSender, String normText) {
        String str;
        String str2 = normSender + " " + normText;
        for (Pair<List<String>, String> pair : serviceMatchers) {
            List<String> listComponent1 = pair.component1();
            String strComponent2 = pair.component2();
            List<String> list = listComponent1;
            boolean z = false;
            if ((list instanceof Collection) && list.isEmpty()) {
                str = str2;
            } else {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = str2;
                        break;
                    }
                    str = str2;
                    if (StringsKt.contains$default((CharSequence) str2, (CharSequence) it.next(), false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                    str2 = str;
                }
            }
            if (z) {
                return strComponent2;
            }
            str2 = str;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OtpExtractionResult extract$default(OtpExtractor otpExtractor, String str, String str2, Set set, Set set2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            set = SetsKt.emptySet();
        }
        if ((i & 8) != 0) {
            set2 = SetsKt.emptySet();
        }
        return otpExtractor.extract(str, str2, set, set2);
    }

    private final String normalizePersianText(String input) {
        char c;
        if (input.length() == 0) {
            return input;
        }
        StringBuilder sb = new StringBuilder(input.length());
        int length = input.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = input.charAt(i);
            if (1776 <= cCharAt && cCharAt < 1786) {
                c = (char) ((cCharAt - 1776) + 48);
            } else if (1632 <= cCharAt && cCharAt < 1642) {
                c = (char) ((cCharAt - 1632) + 48);
            } else if (cCharAt == 1610) {
                c = 1740;
            } else if (cCharAt == 1603) {
                c = 1705;
            } else if (cCharAt == 1571 || cCharAt == 1573) {
                c = 1575;
            } else {
                c = 'A' <= cCharAt && cCharAt < '[' ? (char) (cCharAt + ' ') : cCharAt;
            }
            sb.append(c);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final boolean overlapsExcluded(int start, int endExclusive, List<IntRange> excludedSpans) {
        IntRange intRangeUntil = RangesKt.until(start, endExclusive);
        List<IntRange> list = excludedSpans;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (IntRange intRange : list) {
            if (intRangeUntil.getFirst() <= intRange.getLast() && intRange.getFirst() <= intRangeUntil.getLast()) {
                return true;
            }
        }
        return false;
    }

    private final CandidateEvaluation scoreCandidate(Candidate candidate, String normText, String otpKeywordScanText, boolean hasAnyStrongOtpKeyword, boolean hasAnyMediumOtpKeyword) {
        int i;
        String term;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        String categoryLabel;
        String categoryLabel2;
        int weight;
        String str;
        int i3;
        Iterator<KeywordRule> it;
        int weight2;
        boolean z4;
        String str2;
        int i4;
        int weight3;
        int i5 = 0;
        String categoryLabel3 = "کد تایید";
        String str3 = null;
        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) normText, '\n', RangesKt.coerceAtLeast(candidate.getStart() - 1, 0), false, 4, (Object) null);
        int i6 = iLastIndexOf$default < 0 ? 0 : iLastIndexOf$default + 1;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) normText, '\n', candidate.getEndExclusive(), false, 4, (Object) null);
        if (iIndexOf$default < 0) {
            iIndexOf$default = normText.length();
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(candidate.getStart() - 55, 0);
        String strSubstring = otpKeywordScanText.substring(iCoerceAtLeast, candidate.getStart());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = normText.substring(Math.max(i6, candidate.getStart() - 25), candidate.getStart());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = otpKeywordScanText.substring(candidate.getEndExclusive(), RangesKt.coerceAtMost(candidate.getEndExclusive() + 35, normText.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        int i7 = 18;
        String strSubstring4 = normText.substring(candidate.getEndExclusive(), Math.min(iIndexOf$default, candidate.getEndExclusive() + 18));
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        List<String> list = amountKeywords;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
            term = null;
            z = false;
        } else {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    i = i5;
                    term = str3;
                    z = false;
                    break;
                }
                String str4 = (String) it2.next();
                i = i5;
                term = str3;
                int i8 = iIndexOf$default;
                int i9 = iCoerceAtLeast;
                if (StringsKt.contains$default((CharSequence) strSubstring4, (CharSequence) str4, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) strSubstring2, (CharSequence) str4, false, 2, (Object) null)) {
                    z = true;
                    break;
                }
                i5 = i;
                str3 = term;
                iIndexOf$default = i8;
                iCoerceAtLeast = i9;
            }
        }
        if (z) {
            return new CandidateEvaluation(-100, "کد تایید", null);
        }
        List<String> list2 = cardKeywords;
        boolean z5 = false;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            z2 = false;
        } else {
            Iterator it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                String str5 = (String) it3.next();
                List<String> list3 = list2;
                boolean z6 = z5;
                Iterator it4 = it3;
                if (StringsKt.contains$default((CharSequence) strSubstring2, (CharSequence) str5, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) strSubstring4, (CharSequence) str5, false, 2, (Object) null)) {
                    z2 = true;
                    break;
                }
                list2 = list3;
                z5 = z6;
                it3 = it4;
            }
        }
        if (z2) {
            return new CandidateEvaluation(-100, "کد تایید", null);
        }
        List<String> list4 = trackingKeywords;
        boolean z7 = false;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            z3 = false;
        } else {
            Iterator it5 = list4.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z3 = false;
                    break;
                }
                String str6 = (String) it5.next();
                List<String> list5 = list4;
                boolean z8 = z7;
                Iterator it6 = it5;
                if (StringsKt.contains$default((CharSequence) strSubstring2, (CharSequence) str6, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) strSubstring4, (CharSequence) str6, false, 2, (Object) null)) {
                    z3 = true;
                    break;
                }
                list4 = list5;
                z7 = z8;
                it5 = it6;
            }
        }
        if (!z3) {
            i2 = i;
        } else {
            if (!hasAnyStrongOtpKeyword && !hasAnyMediumOtpKeyword) {
                return new CandidateEvaluation(-100, "کد تایید", null);
            }
            i2 = i - 85;
        }
        int i10 = 0;
        for (KeywordRule keywordRule : strongOtpKeywords) {
            int iLastIndexOf$default2 = StringsKt.lastIndexOf$default((CharSequence) strSubstring, keywordRule.getTerm(), 0, false, 6, (Object) null);
            if (iLastIndexOf$default2 >= 0) {
                int weight4 = keywordRule.getWeight() + (strSubstring.length() - (iLastIndexOf$default2 + keywordRule.getTerm().length()) <= i7 ? 26 : 14);
                if (weight4 > i10) {
                    i10 = weight4;
                    categoryLabel3 = keywordRule.getCategoryLabel();
                    term = keywordRule.getTerm();
                    i7 = 18;
                } else {
                    z4 = z3;
                    str2 = categoryLabel3;
                    i4 = i2;
                    z3 = z4;
                    categoryLabel3 = str2;
                    i2 = i4;
                    i7 = 18;
                }
            } else {
                z4 = z3;
                str2 = categoryLabel3;
                i4 = i2;
                if (!StringsKt.contains$default((CharSequence) strSubstring3, (CharSequence) keywordRule.getTerm(), false, 2, (Object) null) || (weight3 = keywordRule.getWeight() + 12) <= i10) {
                    z3 = z4;
                    categoryLabel3 = str2;
                    i2 = i4;
                    i7 = 18;
                } else {
                    i10 = weight3;
                    categoryLabel3 = keywordRule.getCategoryLabel();
                    term = keywordRule.getTerm();
                    z3 = z4;
                    i2 = i4;
                    i7 = 18;
                }
            }
        }
        String str7 = categoryLabel3;
        int i11 = i2;
        if (i10 == 0) {
            Iterator<KeywordRule> it7 = mediumOtpKeywords.iterator();
            loop1: while (true) {
                categoryLabel = str7;
                while (it7.hasNext()) {
                    KeywordRule next = it7.next();
                    int iLastIndexOf$default3 = StringsKt.lastIndexOf$default((CharSequence) strSubstring, next.getTerm(), 0, false, 6, (Object) null);
                    if (iLastIndexOf$default3 >= 0) {
                        int weight5 = next.getWeight() + (strSubstring.length() - (next.getTerm().length() + iLastIndexOf$default3) <= 15 ? 22 : 10);
                        if (weight5 > i10) {
                            i10 = weight5;
                            categoryLabel = next.getCategoryLabel();
                            term = next.getTerm();
                        } else {
                            it = it7;
                            str7 = categoryLabel;
                            it7 = it;
                        }
                    } else {
                        it = it7;
                        str7 = categoryLabel;
                        if (!StringsKt.contains$default((CharSequence) strSubstring3, (CharSequence) next.getTerm(), false, 2, (Object) null) || (weight2 = next.getWeight() + 8) <= i10) {
                            break;
                        }
                        i10 = weight2;
                        categoryLabel = next.getCategoryLabel();
                        term = next.getTerm();
                        it7 = it;
                    }
                }
                break loop1;
            }
        } else {
            categoryLabel = str7;
        }
        if (i10 == 0 && hasAnyStrongOtpKeyword) {
            List<KeywordRule> list6 = strongOtpKeywords;
            boolean z9 = false;
            Iterator it8 = list6.iterator();
            while (it8.hasNext()) {
                Object next2 = it8.next();
                List<KeywordRule> list7 = list6;
                String str8 = categoryLabel;
                boolean z10 = z9;
                int i12 = i10;
                Iterator it9 = it8;
                if (StringsKt.contains$default((CharSequence) otpKeywordScanText, (CharSequence) ((KeywordRule) next2).getTerm(), false, 2, (Object) null)) {
                    KeywordRule keywordRule2 = (KeywordRule) next2;
                    weight = keywordRule2.getWeight() - 8;
                    categoryLabel2 = keywordRule2.getCategoryLabel();
                    term = keywordRule2.getTerm();
                } else {
                    list6 = list7;
                    z9 = z10;
                    categoryLabel = str8;
                    i10 = i12;
                    it8 = it9;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        String str9 = categoryLabel;
        int i13 = i10;
        if (i13 == 0 && hasAnyMediumOtpKeyword) {
            List<KeywordRule> list8 = mediumOtpKeywords;
            boolean z11 = false;
            Iterator it10 = list8.iterator();
            while (it10.hasNext()) {
                Object next3 = it10.next();
                List<KeywordRule> list9 = list8;
                boolean z12 = z11;
                Iterator it11 = it10;
                if (StringsKt.contains$default((CharSequence) otpKeywordScanText, (CharSequence) ((KeywordRule) next3).getTerm(), false, 2, (Object) null)) {
                    KeywordRule keywordRule3 = (KeywordRule) next3;
                    weight = keywordRule3.getWeight() - 10;
                    categoryLabel2 = keywordRule3.getCategoryLabel();
                    term = keywordRule3.getTerm();
                } else {
                    z11 = z12;
                    list8 = list9;
                    it10 = it11;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        categoryLabel2 = str9;
        weight = i13;
        int i14 = i11 + weight;
        String strSubstring5 = normText.substring(RangesKt.coerceAtLeast(candidate.getStart() - 10, 0), candidate.getStart());
        Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
        String string = StringsKt.trimEnd((CharSequence) strSubstring5).toString();
        if (StringsKt.endsWith$default(string, ":", false, 2, (Object) null) || StringsKt.endsWith$default(string, "：", false, 2, (Object) null) || StringsKt.endsWith$default(string, "-", false, 2, (Object) null) || StringsKt.endsWith$default(string, "=", false, 2, (Object) null)) {
            i14 += 8;
        }
        if (candidate.getHasGooglePrefix()) {
            i14 += 55;
            categoryLabel2 = "کد امنیتی گوگل";
            str = term == null ? "G-" : term;
        } else {
            str = term;
        }
        if (candidate.isHyphenated()) {
            i14 += 8;
        }
        switch (candidate.getCleanDigits().length()) {
            case 4:
                i3 = 6;
                break;
            case 5:
            case 6:
                i3 = 12;
                break;
            case 7:
            case 8:
                i3 = 4;
                break;
            default:
                i3 = 0;
                break;
        }
        int i15 = i14 + i3;
        Integer intOrNull = StringsKt.toIntOrNull(candidate.getCleanDigits());
        if (intOrNull != null) {
            int iIntValue = intOrNull.intValue();
            if ((1380 <= iIntValue && iIntValue < 1421) && weight < 50) {
                i15 -= 25;
            }
        }
        if (intOrNull != null) {
            int iIntValue2 = intOrNull.intValue();
            if ((2020 <= iIntValue2 && iIntValue2 < 2036) && weight < 50) {
                i15 -= 25;
            }
        }
        return new CandidateEvaluation(i15, categoryLabel2, str);
    }

    private final String stripTrackingKeywordsForOtpScan(String normText) {
        String strReplace$default = normText;
        for (String str : trackingKeywords) {
            if (StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) str, false, 2, (Object) null)) {
                strReplace$default = StringsKt.replace$default(strReplace$default, str, StringsKt.repeat(" ", str.length()), false, 4, (Object) null);
            }
        }
        return strReplace$default;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00c1 A[EDGE_INSN: B:111:0x00c1->B:39:0x00c1 BREAK  A[LOOP:0: B:23:0x006f->B:37:0x00ba], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0144 A[EDGE_INSN: B:114:0x0144->B:60:0x0144 BREAK  A[LOOP:1: B:44:0x00e9->B:58:0x0137], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba A[LOOP:0: B:23:0x006f->B:37:0x00ba, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0137 A[LOOP:1: B:44:0x00e9->B:58:0x0137, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.domain.otp.OtpExtractionResult extract(java.lang.String r34, java.lang.String r35, java.util.Set<java.lang.String> r36, java.util.Set<java.lang.String> r37) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.domain.otp.OtpExtractor.extract(java.lang.String, java.lang.String, java.util.Set, java.util.Set):com.example.domain.otp.OtpExtractionResult");
    }

    public final String normalizeDigits(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length() == 0) {
            return input;
        }
        StringBuilder sb = new StringBuilder(input.length());
        int length = input.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = input.charAt(i);
            if (1776 <= cCharAt && cCharAt < 1786) {
                sb.append((char) ((cCharAt - 1776) + 48));
            } else if (1632 <= cCharAt && cCharAt < 1642) {
                sb.append((char) ((cCharAt - 1632) + 48));
            } else {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String toPersianDigits(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb = new StringBuilder(input.length());
        int length = input.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = input.charAt(i);
            if ('0' <= cCharAt && cCharAt < ':') {
                sb.append((char) ((cCharAt - '0') + 1776));
            } else {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
