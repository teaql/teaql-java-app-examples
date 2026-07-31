package com.example.fifaworldcupservice;

import io.teaql.core.meta.EntityDescriptor;
import io.teaql.core.meta.EntityMetaAssembler;
import io.teaql.core.meta.EntityMetaFactory;
import io.teaql.core.meta.PropertyDescriptor;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class EntityMetaRegistry implements EntityMetaAssembler {
  private EntityMetaFactory $factory;

  @Override
  public void assemble(EntityMetaFactory factory) {
    this.$factory = factory;
    registerTournament();
    registerMatchStage();
    registerMatchStatus();
    registerGoalCategory();
    registerCardCategory();
    registerConfederation();
    registerTournamentTeam();
    registerMatchGroup();
    registerTournamentMatch();
    registerMatchGoal();
    registerMatchCard();
    registerGroupStanding();
  }
  private void registerMatchStage() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.matchstage.MatchStage.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.matchstage.MatchStage.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.matchstage.MatchStage::new);
      entityDescriptor.with("constant", "true")
      .with("identifier", "code")
      .with("name", "Match Stage")
      .with("module", "Basic Data")
      .with("module_key", "basic-data");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchstage.MatchStage.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchstage.MatchStage.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor code = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchstage.MatchStage.CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchstage.MatchStage.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.MATCH_STAGE_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchstage.MatchStage.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstage.MatchStage.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("candidates", "1001,1002,1003,1004,1005,1006,1007")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstage.MatchStage.NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "Group,Round of 32,Round of 16,Quarter Final,Semi Final,Third Place,Final")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstage.MatchStage.CODE_PROPERTY).with("identifier", "true")
      .with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "GROUP,ROUND_OF_32,ROUND_OF_16,QUARTER_FINAL,SEMI_FINAL,THIRD_PLACE,FINAL")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstage.MatchStage.TOURNAMENT_PROPERTY).with("candidates", "tournament()");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstage.MatchStage.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerMatchStatus() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.matchstatus.MatchStatus.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.matchstatus.MatchStatus.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.matchstatus.MatchStatus::new);
      entityDescriptor.with("constant", "true")
      .with("identifier", "code")
      .with("name", "Match Status")
      .with("module", "Basic Data")
      .with("module_key", "basic-data");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchstatus.MatchStatus.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchstatus.MatchStatus.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor code = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchstatus.MatchStatus.CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchstatus.MatchStatus.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.MATCH_STATUS_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchstatus.MatchStatus.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstatus.MatchStatus.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("candidates", "1001,1002,1003,1004")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstatus.MatchStatus.NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "Scheduled,Live,Finished,Postponed")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstatus.MatchStatus.CODE_PROPERTY).with("identifier", "true")
      .with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "SCHEDULED,LIVE,FINISHED,POSTPONED")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstatus.MatchStatus.TOURNAMENT_PROPERTY).with("candidates", "tournament()");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchstatus.MatchStatus.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerGoalCategory() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.goalcategory.GoalCategory.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.goalcategory.GoalCategory.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.goalcategory.GoalCategory::new);
      entityDescriptor.with("constant", "true")
      .with("identifier", "code")
      .with("name", "Goal Category")
      .with("module", "Basic Data")
      .with("module_key", "basic-data");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.goalcategory.GoalCategory.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.goalcategory.GoalCategory.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor code = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.goalcategory.GoalCategory.CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.goalcategory.GoalCategory.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.GOAL_CATEGORY_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.goalcategory.GoalCategory.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.goalcategory.GoalCategory.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("candidates", "1001,1002,1003,1004")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.goalcategory.GoalCategory.NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "Normal,Penalty,Own Goal,Free Kick")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.goalcategory.GoalCategory.CODE_PROPERTY).with("identifier", "true")
      .with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "NORMAL,PENALTY,OWN_GOAL,FREE_KICK")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.goalcategory.GoalCategory.TOURNAMENT_PROPERTY).with("candidates", "tournament()");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.goalcategory.GoalCategory.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerCardCategory() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.cardcategory.CardCategory.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.cardcategory.CardCategory.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.cardcategory.CardCategory::new);
      entityDescriptor.with("constant", "true")
      .with("identifier", "code")
      .with("name", "Card Category")
      .with("module", "Basic Data")
      .with("module_key", "basic-data");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.cardcategory.CardCategory.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.cardcategory.CardCategory.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor code = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.cardcategory.CardCategory.CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.cardcategory.CardCategory.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.CARD_CATEGORY_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.cardcategory.CardCategory.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.cardcategory.CardCategory.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("candidates", "1001,1002,1003")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.cardcategory.CardCategory.NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "Yellow,Red,Second Yellow")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.cardcategory.CardCategory.CODE_PROPERTY).with("identifier", "true")
      .with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "YELLOW,RED,SECOND_YELLOW")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.cardcategory.CardCategory.TOURNAMENT_PROPERTY).with("candidates", "tournament()");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.cardcategory.CardCategory.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerConfederation() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.confederation.Confederation.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.confederation.Confederation.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.confederation.Confederation::new);
      entityDescriptor.with("constant", "true")
      .with("identifier", "code")
      .with("name", "Confederation")
      .with("module", "Basic Data")
      .with("module_key", "basic-data");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.confederation.Confederation.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor name = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.confederation.Confederation.NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor code = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.confederation.Confederation.CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.confederation.Confederation.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.CONFEDERATION_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.confederation.Confederation.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.confederation.Confederation.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("candidates", "1001,1002,1003,1004,1005,1006")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.confederation.Confederation.NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "AFC,CAF,CONCACAF,CONMEBOL,OFC,UEFA")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.confederation.Confederation.CODE_PROPERTY).with("identifier", "true")
      .with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "AFC,CAF,CONCACAF,CONMEBOL,OFC,UEFA")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.confederation.Confederation.TOURNAMENT_PROPERTY).with("candidates", "tournament()");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.confederation.Confederation.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerTournament() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.tournament.Tournament.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.tournament.Tournament::new);
      entityDescriptor.with("name", "Tournament")
      .with("module", "Tournament Management")
      .with("module_key", "tournament-management");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournament.Tournament.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor tournamentName = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournament.Tournament.TOURNAMENT_NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor hostCountries = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournament.Tournament.HOST_COUNTRIES_PROPERTY, String.class)
      ;
      PropertyDescriptor startDate = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournament.Tournament.START_DATE_PROPERTY, LocalDate.class)
      ;
      PropertyDescriptor endDate = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournament.Tournament.END_DATE_PROPERTY, LocalDate.class)
      ;
      PropertyDescriptor totalTeams = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournament.Tournament.TOTAL_TEAMS_PROPERTY, Integer.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournament.Tournament.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournament.Tournament.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournament.Tournament.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournament.Tournament.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournament.Tournament.TOURNAMENT_NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "FIFA World Cup 2026")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournament.Tournament.HOST_COUNTRIES_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("candidates", "United States, Mexico, Canada")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournament.Tournament.START_DATE_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDate")
      .with("candidates", "2026-06-11")
      .with("sqlType", "DATE")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "Date")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournament.Tournament.END_DATE_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDate")
      .with("candidates", "2026-07-19")
      .with("sqlType", "DATE")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "Date")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournament.Tournament.TOTAL_TEAMS_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("candidates", "48")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournament.Tournament.CREATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDateTime")
      .with("candidates", "createTime()")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournament.Tournament.UPDATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("updateFunction", "now")
      .with("javaType", "java.time.LocalDateTime")
      .with("candidates", "updateTime()")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournament.Tournament.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerTournamentTeam() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.tournamentteam.TournamentTeam::new);
      entityDescriptor.with("name", "Tournament Team")
      .with("module", "Tournament Management")
      .with("module_key", "tournament-management");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor teamName = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.TEAM_NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor teamCode = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.TEAM_CODE_PROPERTY, String.class)
      ;
      PropertyDescriptor emojiFlag = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.EMOJI_FLAG_PROPERTY, String.class)
      ;
      PropertyDescriptor fifaRanking = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.FIFA_RANKING_PROPERTY, Integer.class)
      ;
      PropertyDescriptor managerName = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.MANAGER_NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor confederation = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.CONFEDERATION_PROPERTY, com.example.fifaworldcupservice.confederation.Confederation.INTERNAL_TYPE, com.example.fifaworldcupservice.confederation.Confederation.TOURNAMENT_TEAM_LIST_PROPERTY, com.example.fifaworldcupservice.confederation.Confederation.class)
      ;
      PropertyDescriptor groupLetter = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.GROUP_LETTER_PROPERTY, String.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.TOURNAMENT_TEAM_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.TEAM_NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.TEAM_CODE_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.EMOJI_FLAG_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.FIFA_RANKING_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.MANAGER_NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");


      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.GROUP_LETTER_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");


      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.CREATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.UPDATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("updateFunction", "now")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentteam.TournamentTeam.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerMatchGroup() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.matchgroup.MatchGroup.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.matchgroup.MatchGroup.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.matchgroup.MatchGroup::new);
      entityDescriptor.with("name", "Match Group")
      .with("module", "Tournament Management")
      .with("module_key", "tournament-management");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor groupLetter = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.GROUP_LETTER_PROPERTY, String.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchgroup.MatchGroup.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.MATCH_GROUP_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.GROUP_LETTER_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");


      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.CREATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.UPDATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("updateFunction", "now")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgroup.MatchGroup.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerTournamentMatch() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch::new);
      entityDescriptor.with("name", "Tournament Match")
      .with("module", "Match Management")
      .with("module_key", "match-management");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor matchNumber = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.MATCH_NUMBER_PROPERTY, Integer.class)
      ;
      PropertyDescriptor matchDate = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.MATCH_DATE_PROPERTY, LocalDate.class)
      ;
      PropertyDescriptor venueName = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.VENUE_NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor venueCity = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.VENUE_CITY_PROPERTY, String.class)
      ;
      PropertyDescriptor venueCountry = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.VENUE_COUNTRY_PROPERTY, String.class)
      ;
      PropertyDescriptor homeScore = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.HOME_SCORE_PROPERTY, Integer.class)
      ;
      PropertyDescriptor awayScore = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.AWAY_SCORE_PROPERTY, Integer.class)
      ;
      PropertyDescriptor extraTimeHome = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.EXTRA_TIME_HOME_PROPERTY, Integer.class)
      ;
      PropertyDescriptor extraTimeAway = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.EXTRA_TIME_AWAY_PROPERTY, Integer.class)
      ;
      PropertyDescriptor penaltyHome = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.PENALTY_HOME_PROPERTY, Integer.class)
      ;
      PropertyDescriptor penaltyAway = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.PENALTY_AWAY_PROPERTY, Integer.class)
      ;
      PropertyDescriptor homeTeam = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.HOME_TEAM_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.INTERNAL_TYPE, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.TOURNAMENT_MATCH_LIST_AS_HOME_TEAM_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.class)
      ;
      PropertyDescriptor awayTeam = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.AWAY_TEAM_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.INTERNAL_TYPE, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.TOURNAMENT_MATCH_LIST_AS_AWAY_TEAM_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.class)
      ;
      PropertyDescriptor matchStage = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.MATCH_STAGE_PROPERTY, com.example.fifaworldcupservice.matchstage.MatchStage.INTERNAL_TYPE, com.example.fifaworldcupservice.matchstage.MatchStage.TOURNAMENT_MATCH_LIST_PROPERTY, com.example.fifaworldcupservice.matchstage.MatchStage.class)
      ;
      PropertyDescriptor matchGroup = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.MATCH_GROUP_PROPERTY, com.example.fifaworldcupservice.matchgroup.MatchGroup.INTERNAL_TYPE, com.example.fifaworldcupservice.matchgroup.MatchGroup.TOURNAMENT_MATCH_LIST_PROPERTY, com.example.fifaworldcupservice.matchgroup.MatchGroup.class)
      ;
      PropertyDescriptor matchStatus = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.MATCH_STATUS_PROPERTY, com.example.fifaworldcupservice.matchstatus.MatchStatus.INTERNAL_TYPE, com.example.fifaworldcupservice.matchstatus.MatchStatus.TOURNAMENT_MATCH_LIST_PROPERTY, com.example.fifaworldcupservice.matchstatus.MatchStatus.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.TOURNAMENT_MATCH_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.MATCH_NUMBER_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.MATCH_DATE_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDate")
      .with("sqlType", "DATE")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "Date")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.VENUE_NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.VENUE_CITY_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.VENUE_COUNTRY_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.HOME_SCORE_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.AWAY_SCORE_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.EXTRA_TIME_HOME_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.EXTRA_TIME_AWAY_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.PENALTY_HOME_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.PENALTY_AWAY_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");







      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.CREATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.UPDATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("updateFunction", "now")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerMatchGoal() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.matchgoal.MatchGoal.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.matchgoal.MatchGoal.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.matchgoal.MatchGoal::new);
      entityDescriptor.with("name", "Match Goal")
      .with("module", "Match Management")
      .with("module_key", "match-management");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor playerName = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.PLAYER_NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor minuteScored = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.MINUTE_SCORED_PROPERTY, Integer.class)
      ;
      PropertyDescriptor tournamentMatch = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchgoal.MatchGoal.TOURNAMENT_MATCH_PROPERTY, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.INTERNAL_TYPE, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.MATCH_GOAL_LIST_PROPERTY, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.class)
      ;
      PropertyDescriptor tournamentTeam = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchgoal.MatchGoal.TOURNAMENT_TEAM_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.INTERNAL_TYPE, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.MATCH_GOAL_LIST_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.class)
      ;
      PropertyDescriptor goalCategory = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchgoal.MatchGoal.GOAL_CATEGORY_PROPERTY, com.example.fifaworldcupservice.goalcategory.GoalCategory.INTERNAL_TYPE, com.example.fifaworldcupservice.goalcategory.GoalCategory.MATCH_GOAL_LIST_PROPERTY, com.example.fifaworldcupservice.goalcategory.GoalCategory.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchgoal.MatchGoal.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.MATCH_GOAL_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.PLAYER_NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.MINUTE_SCORED_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");





      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.CREATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.UPDATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("updateFunction", "now")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchgoal.MatchGoal.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerMatchCard() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.matchcard.MatchCard.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.matchcard.MatchCard.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.matchcard.MatchCard::new);
      entityDescriptor.with("name", "Match Card")
      .with("module", "Match Management")
      .with("module_key", "match-management");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchcard.MatchCard.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor playerName = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchcard.MatchCard.PLAYER_NAME_PROPERTY, String.class)
      ;
      PropertyDescriptor minuteIssued = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchcard.MatchCard.MINUTE_ISSUED_PROPERTY, Integer.class)
      ;
      PropertyDescriptor tournamentMatch = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchcard.MatchCard.TOURNAMENT_MATCH_PROPERTY, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.INTERNAL_TYPE, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.MATCH_CARD_LIST_PROPERTY, com.example.fifaworldcupservice.tournamentmatch.TournamentMatch.class)
      ;
      PropertyDescriptor tournamentTeam = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchcard.MatchCard.TOURNAMENT_TEAM_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.INTERNAL_TYPE, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.MATCH_CARD_LIST_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.class)
      ;
      PropertyDescriptor cardCategory = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchcard.MatchCard.CARD_CATEGORY_PROPERTY, com.example.fifaworldcupservice.cardcategory.CardCategory.INTERNAL_TYPE, com.example.fifaworldcupservice.cardcategory.CardCategory.MATCH_CARD_LIST_PROPERTY, com.example.fifaworldcupservice.cardcategory.CardCategory.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.matchcard.MatchCard.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.MATCH_CARD_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchcard.MatchCard.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchcard.MatchCard.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.matchcard.MatchCard.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchcard.MatchCard.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchcard.MatchCard.PLAYER_NAME_PROPERTY).with("isPassword", "false")
      .with("max", "100")
      .with("isVersion", "false")
      .with("javaType", "java.lang.String")
      .with("sqlType", "VARCHAR(<max>)")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("isString", "true")
      .with("isDate", "false")
      .with("graphqlType", "String")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchcard.MatchCard.MINUTE_ISSUED_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");





      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchcard.MatchCard.CREATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchcard.MatchCard.UPDATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("updateFunction", "now")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.matchcard.MatchCard.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
  private void registerGroupStanding() {
      EntityDescriptor entityDescriptor = new EntityDescriptor();
      entityDescriptor.setType(com.example.fifaworldcupservice.groupstanding.GroupStanding.INTERNAL_TYPE);
      entityDescriptor.setTargetType(com.example.fifaworldcupservice.groupstanding.GroupStanding.class);
      entityDescriptor.setEntitySupplier(com.example.fifaworldcupservice.groupstanding.GroupStanding::new);
      entityDescriptor.with("name", "Group Standing")
      .with("module", "Standings")
      .with("module_key", "standings");

      PropertyDescriptor id = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.ID_PROPERTY, Long.class)
      ;
      PropertyDescriptor played = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.PLAYED_PROPERTY, Integer.class)
      ;
      PropertyDescriptor won = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.WON_PROPERTY, Integer.class)
      ;
      PropertyDescriptor drawn = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.DRAWN_PROPERTY, Integer.class)
      ;
      PropertyDescriptor lost = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.LOST_PROPERTY, Integer.class)
      ;
      PropertyDescriptor goalsFor = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.GOALS_FOR_PROPERTY, Integer.class)
      ;
      PropertyDescriptor goalsAgainst = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.GOALS_AGAINST_PROPERTY, Integer.class)
      ;
      PropertyDescriptor goalDifference = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.GOAL_DIFFERENCE_PROPERTY, Integer.class)
      ;
      PropertyDescriptor points = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.POINTS_PROPERTY, Integer.class)
      ;
      PropertyDescriptor standingRank = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.STANDING_RANK_PROPERTY, Integer.class)
      ;
      PropertyDescriptor tournamentTeam = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.groupstanding.GroupStanding.TOURNAMENT_TEAM_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.INTERNAL_TYPE, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.GROUP_STANDING_LIST_PROPERTY, com.example.fifaworldcupservice.tournamentteam.TournamentTeam.class)
      ;
      PropertyDescriptor matchGroup = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.groupstanding.GroupStanding.MATCH_GROUP_PROPERTY, com.example.fifaworldcupservice.matchgroup.MatchGroup.INTERNAL_TYPE, com.example.fifaworldcupservice.matchgroup.MatchGroup.GROUP_STANDING_LIST_PROPERTY, com.example.fifaworldcupservice.matchgroup.MatchGroup.class)
      ;
      PropertyDescriptor tournament = 
      entityDescriptor.addObjectProperty($factory, com.example.fifaworldcupservice.groupstanding.GroupStanding.TOURNAMENT_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.INTERNAL_TYPE, com.example.fifaworldcupservice.tournament.Tournament.GROUP_STANDING_LIST_PROPERTY, com.example.fifaworldcupservice.tournament.Tournament.class)
      ;
      PropertyDescriptor createTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.CREATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor updateTime = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.UPDATE_TIME_PROPERTY, LocalDateTime.class)
      ;
      PropertyDescriptor version = 
      entityDescriptor.addSimpleProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.VERSION_PROPERTY, Long.class)
      ;
      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.ID_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "true")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.PLAYED_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.WON_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.DRAWN_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.LOST_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.GOALS_FOR_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.GOALS_AGAINST_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.GOAL_DIFFERENCE_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.POINTS_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.STANDING_RANK_PROPERTY).with("isPassword", "false")
      .with("db2_sqlType", "decimal(19,7)")
      .with("isVersion", "false")
      .with("oracle_sqlType", "number(19,7)")
      .with("javaType", "java.lang.Integer")
      .with("sqlType", "INTEGER")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "true")
      .with("isInt", "true")
      .with("isString", "false")
      .with("isDate", "false")
      .with("graphqlType", "Int")
      .with("isTime", "false")
      .with("isText", "false");




      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.CREATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.UPDATE_TIME_PROPERTY).with("isPassword", "false")
      .with("isVersion", "false")
      .with("updateFunction", "now")
      .with("javaType", "java.time.LocalDateTime")
      .with("sqlType", "TIMESTAMP")
      .with("isId", "false")
      .with("isBool", "false")
      .with("isBaseEntityField", "false")
      .with("isNumber", "false")
      .with("mssql_sqlType", "dateTime")
      .with("isDateTime", "true")
      .with("createFunction", "now")
      .with("isDate", "true")
      .with("isString", "false")
      .with("graphqlType", "LocalTime")
      .with("isTime", "true")
      .with("isText", "false");

      entityDescriptor.findProperty(com.example.fifaworldcupservice.groupstanding.GroupStanding.VERSION_PROPERTY).with("isPassword", "false")
      .with("isVersion", "true")
      .with("oracle_sqlType", "number(11)")
      .with("javaType", "java.lang.Long")
      .with("sqlType", "BIGINT")
      .with("isId", "false")
      .with("isBaseEntityField", "true")
      .with("isBool", "false")
      .with("isNumber", "false")
      .with("isString", "false")
      .with("isDate", "false")
      .with("snowflake_sqlType", "number")
      .with("graphqlType", "Long")
      .with("isTime", "false")
      .with("isText", "false");

      $factory.register(entityDescriptor);
  }
}