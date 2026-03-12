package com.lab1.task3;

/**
 * Состояния ионно-реактивного дельта-катера.
 *
 * <pre>
 *                   launch()
 *  DOCKED ─────────────────────► NAVIGATING
 *    ▲                               │  ▲
 *    │         dock()                │  │
 *    ◄───────────────────────────────┘  │
 *                                       │ accelerate()
 *                        decelerate()   │
 *                    RACING ◄───────────┘
 *                       │
 *                       │ breakdown()
 *                       ▼
 *  NAVIGATING ──────► MAINTENANCE ──── repair() ──► DOCKED
 * </pre>
 */
public enum VehicleState {

    // Пришвартован у дока, двигатели выключены
    DOCKED,

    // В режиме навигации — движется по морю
    NAVIGATING,

    // Гоночный режим — максимальная скорость
    RACING,

    // Технического обслуживание после поломки
    MAINTENANCE
}

