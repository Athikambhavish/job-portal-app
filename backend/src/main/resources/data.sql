-- Seed data for job_posts table
-- Spring Boot will auto-run this file on startup (ddl-auto=update + spring.sql.init.mode=always)

INSERT IGNORE INTO job_posts (id, profile, `desc`, exp, techs) VALUES
(1, 'developer',         'Software engineer who can work on enterprise projects using spring boot and mongodb and react', 1,  'java,jee,spring,springboot,microservices'),
(2, 'java developer',   'Senior Software engineer with java skillset expert in core java and concurrency',               5,  'java,jee,spring,springboot,microservices,threads'),
(3, 'Architect',        'Associate consultant architecture of software, Agile, Devops',                                  10, 'java,jee,spring,springboot,microservices,AWS,Azure,devops'),
(4, 'Senior Architect', 'Senior Associate consultant for Mumbai Location',                                               15, 'java,jee,spring,springboot,microservices'),
(5, 'Senior Manager',   'Manager for onsite projects in US and UK',                                                     15, 'Java,Blockchain,android,datascience'),
(6, 'development',      'Devops Engineer worked on kubernetes, ansible, docker',                                         12, 'c,c++,java,kubernetes'),
(7, 'development',      'Senior Software engineer for a Data department',                                                15, 'microservices,hadoop,bigdata'),
(8, 'Junior DataScientist', 'DataScientist who has end-to-end project experience',                                      12, 'python,numpy,pandas,matplotlib'),
(9, 'Expert DataScientist', 'Senior Data Scientist',                                                                    15, 'python,libraries'),
(10,'Java Expert',      'Associate consultant for Cloud AWS, PCF, Azure, Redhat',                                       10, 'java,jee,design patterns,springboot,cloud,microservices');
