package org.telegram.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;

/**
 * kentGram feature settings. Local preferences are deliberately kept separate
 * from Telegram account data; server-backed controls are shown as unavailable
 * until the kentGram service is configured.
 */
public class KentGramFeaturesActivity extends BaseFragment {
    public static final int SECTION_ID = 0;
    public static final int SECTION_NFT = 1;
    public static final int SECTION_LABS = 2;
    public static final int SECTION_THEMES = 3;
    public static final int SECTION_BADGES = 4;
    public static final int SECTION_COMMUNITY = 5;
    public static final int SECTION_CONTROL = 6;
    public static final int SECTION_UPDATES = 7;

    private static final String PREFS = "kentgram_feature_preferences";
    private final int section;

    public KentGramFeaturesActivity(int section) {
        this.section = section;
    }

    @Override
    protected boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public View createView(Context context) {
        simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        simpleActionBar.setTitle(titleForSection());
        simpleActionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() {
            @Override
            public void onItemClick(int id) {
                if (id == -1) finishFragment();
            }
        });

        ScrollView scroll = new ScrollView(context);
        scroll.setFillViewport(true);
        LinearLayout content = new LinearLayout(context);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(16), AndroidUtilities.dp(16), AndroidUtilities.dp(28));
        scroll.addView(content, new ScrollView.LayoutParams(-1, -2));

        switch (section) {
            case SECTION_ID:
                addInfo(context, content, "kentGram ID", "Персональный идентификатор профиля. Служба выдачи и синхронизации ID будет подключена через сервер kentGram.");
                break;
            case SECTION_NFT:
                addInfo(context, content, "NFT Username Orbits", "Настройки орбит NFT-юзернеймов. Отображение NFT будет включено после подключения источника подтверждённых NFT-имён.");
                addToggle(context, content, "Показывать NFT-орбиты", "Сохраняет предпочтение отображения орбит на этом устройстве.", "nft_orbits_visible", true);
                addToggle(context, content, "Показывать в своём профиле", "Отдельное управление видимостью NFT-орбит в вашем профиле.", "nft_orbits_show_own", true);
                addToggle(context, content, "Показывать в чужих профилях", "Отдельное управление видимостью NFT-орбит у других пользователей.", "nft_orbits_show_other", true);
                addToggle(context, content, "Анимация орбит", "Предпочтение анимации сфер и орбит. У ботов анимация отключена.", "nft_orbits_animated", true);
                addToggle(context, content, "Эффект свечения", "Предпочтение свечения NFT-сфер.", "nft_orbits_glow", true);
                addResetHidden(context, content);
                break;
            case SECTION_LABS:
                addInfo(context, content, "kentGram Labs", "Экспериментальные возможности клиента. Переключатели сохраняются локально; функции будут активироваться по мере подключения соответствующих модулей.");
                addToggle(context, content, "Экспериментальные функции", "Разрешить отображение экспериментальных возможностей.", "labs_enabled", false);
                addToggle(context, content, "Экспериментальные анимации", "Разрешить новые эффекты интерфейса.", "labs_animations", true);
                break;
            case SECTION_THEMES:
                addInfo(context, content, "kentGram Themes", "Фирменные темы и оформление. Базовые темы клиента доступны в разделе «Внешний вид».");
                addToggle(context, content, "Liquid Glass", "Предпочтение стеклянного оформления там, где компонент его поддерживает.", "theme_liquid_glass", true);
                addToggle(context, content, "Графитовый стиль", "Предпочтение графитовой палитры kentGram.", "theme_graphite", true);
                break;
            case SECTION_BADGES:
                addInfo(context, content, "kentGram Badges", "Значки и достижения будут отображаться после подключения серверного каталога и проверки прав на выдачу.");
                addToggle(context, content, "Показывать значки профиля", "Локальное предпочтение видимости значков.", "badges_visible", true);
                break;
            case SECTION_COMMUNITY:
                addInfo(context, content, "kentGram Community", "Сообщество, публичный каталог функций и пользовательские публикации требуют серверного API. Личные переписки и приватные данные в публичный каталог не передаются.");
                break;
            case SECTION_CONTROL:
                addInfo(context, content, "kentGram Control", "Серверная панель управления ещё не подключена. Управление ролями, разрешениями, пользователями и аудитом нельзя безопасно реализовать только на стороне APK.");
                break;
            case SECTION_UPDATES:
                addInfo(context, content, "kentGram Updates", "Обновления клиента публикуются в репозитории kentGram. Автоматическая проверка обновлений будет добавлена вместе с серверным API.");
                addToggle(context, content, "Уведомлять об обновлениях", "Сохраняет предпочтение уведомлений об обновлениях.", "updates_notifications", true);
                break;
        }

        fragmentView = scroll;
        return fragmentView;
    }

    private String titleForSection() {
        switch (section) {
            case SECTION_ID: return "kentGram ID";
            case SECTION_NFT: return "NFT Username Orbits";
            case SECTION_LABS: return "kentGram Labs";
            case SECTION_THEMES: return "kentGram Themes";
            case SECTION_BADGES: return "kentGram Badges";
            case SECTION_COMMUNITY: return "kentGram Community";
            case SECTION_CONTROL: return "kentGram Control";
            default: return "kentGram Updates";
        }
    }

    private void addInfo(Context context, LinearLayout parent, String title, String description) {
        TextView heading = new TextView(context);
        heading.setText(title);
        heading.setTextSize(20);
        heading.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        heading.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        heading.setPadding(AndroidUtilities.dp(4), AndroidUtilities.dp(8), AndroidUtilities.dp(4), AndroidUtilities.dp(8));
        parent.addView(heading, new LinearLayout.LayoutParams(-1, -2));

        TextView body = new TextView(context);
        body.setText(description);
        body.setTextSize(14);
        body.setLineSpacing(AndroidUtilities.dp(3), 1f);
        body.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText));
        body.setPadding(AndroidUtilities.dp(4), 0, AndroidUtilities.dp(4), AndroidUtilities.dp(18));
        parent.addView(body, new LinearLayout.LayoutParams(-1, -2));
    }

    private void addResetHidden(Context context, LinearLayout parent) {
        TextView reset = new TextView(context);
        reset.setText("Сбросить список скрытых NFT");
        reset.setTextSize(14);
        reset.setGravity(Gravity.CENTER_VERTICAL);
        reset.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        reset.setPadding(AndroidUtilities.dp(12), 0, AndroidUtilities.dp(12), 0);
        reset.setBackground(Theme.createSelectorDrawable(Theme.getColor(Theme.key_listSelector)));
        parent.addView(reset, new LinearLayout.LayoutParams(-1, AndroidUtilities.dp(48)));
        reset.setOnClickListener(v -> {
            SharedPreferences prefs = ApplicationLoader.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            for (String key : prefs.getAll().keySet()) {
                if (key.startsWith("nft_hidden_")) editor.remove(key);
            }
            editor.apply();
        });
    }

    private void addToggle(Context context, LinearLayout parent, String title, String summary, String key, boolean defaultValue) {
        LinearLayout row = new LinearLayout(context);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(AndroidUtilities.dp(12), AndroidUtilities.dp(8), AndroidUtilities.dp(8), AndroidUtilities.dp(8));
        row.setBackground(Theme.createSelectorDrawable(Theme.getColor(Theme.key_listSelector)));

        LinearLayout labels = new LinearLayout(context);
        labels.setOrientation(LinearLayout.VERTICAL);
        TextView name = new TextView(context);
        name.setText(title);
        name.setTextSize(15);
        name.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        labels.addView(name, new LinearLayout.LayoutParams(-1, -2));
        TextView detail = new TextView(context);
        detail.setText(summary);
        detail.setTextSize(12);
        detail.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText));
        LinearLayout.LayoutParams detailParams = new LinearLayout.LayoutParams(-1, -2);
        detailParams.topMargin = AndroidUtilities.dp(3);
        labels.addView(detail, detailParams);
        row.addView(labels, new LinearLayout.LayoutParams(0, -2, 1f));

        SharedPreferences prefs = ApplicationLoader.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        Switch toggle = new Switch(context);
        toggle.setChecked(prefs.getBoolean(key, defaultValue));
        toggle.setOnCheckedChangeListener((button, checked) -> prefs.edit().putBoolean(key, checked).apply());
        row.addView(toggle, new LinearLayout.LayoutParams(-2, -2));
        row.setOnClickListener(v -> toggle.setChecked(!toggle.isChecked()));

        LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(-1, -2);
        rowParams.bottomMargin = AndroidUtilities.dp(6);
        parent.addView(row, rowParams);
    }
}
